package com.tpln.view.widget.xrecyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.core.utils.L;
import com.tpln.view.R;

public class LoadingMoreFooter extends LinearLayout {
   public static final int STATE_COMPLETE = 1;
   public static final int STATE_LOADING = 0;
   public static final int STATE_NOMORE = 2;
   private String loadingDoneHint;
   private String loadingHint;
   private TextView mText;
   private String noMoreHint;
   private ProgressBar progressCon;

   public LoadingMoreFooter(Context var1) {
      super(var1);
      this.initView();
   }

   public LoadingMoreFooter(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.initView();
   }

   public void destroy() {
      this.progressCon = null;
   }

   public void initView() {
      this.setGravity(17);
      this.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
      ProgressBar var1 = new ProgressBar(this.getContext(), (AttributeSet)null, 16842871);
      this.progressCon = var1;
      var1.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
      this.addView(this.progressCon);
      TextView var2 = new TextView(this.getContext());
      this.mText = var2;
      var2.setText(this.getContext().getString(R.string.listview_loading));
      String var3 = this.loadingHint;
      if (var3 == null || var3.equals("")) {
         this.loadingHint = (String)this.getContext().getText(R.string.listview_loading);
      }

      var3 = this.noMoreHint;
      if (var3 == null || var3.equals("")) {
         this.noMoreHint = (String)this.getContext().getText(R.string.nomore_loading);
      }

      var3 = this.loadingDoneHint;
      if (var3 == null || var3.equals("")) {
         this.loadingDoneHint = (String)this.getContext().getText(R.string.loading_done);
      }

      LinearLayout.LayoutParams var4 = new LinearLayout.LayoutParams(-2, -2);
      var4.setMargins((int)this.getResources().getDimension(R.dimen.dp_10), 0, 0, 0);
      this.mText.setLayoutParams(var4);
      this.addView(this.mText);
   }

   public void setLoadingDoneHint(String var1) {
      this.loadingDoneHint = var1;
   }

   public void setLoadingHint(String var1) {
      this.loadingHint = var1;
   }

   public void setNoMoreHint(String var1) {
      this.noMoreHint = var1;
   }

   public void setProgressStyle(int var1) {
   }

   public void setState(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("state:");
      var2.append(var1);
      L.dl("setState", var2.toString());
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 == 2) {
               this.mText.setText(this.noMoreHint);
               this.mText.setVisibility(8);
               this.setVisibility(8);
            }
         } else {
            this.mText.setText(this.loadingDoneHint);
            this.setVisibility(8);
         }
      } else {
         this.progressCon.setVisibility(0);
         this.mText.setVisibility(0);
         this.mText.setText(this.loadingHint);
         this.setVisibility(0);
      }

   }
}
