package com.tpln.view.widget.guideview;

class BuildException extends RuntimeException {
   private static final long serialVersionUID = 6208777692136933357L;
   private final String mDetailMessage;

   public BuildException() {
      this.mDetailMessage = "General error.";
   }

   public BuildException(String var1) {
      this.mDetailMessage = var1;
   }

   public String getMessage() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Build GuideFragment failed: ");
      var1.append(this.mDetailMessage);
      return var1.toString();
   }
}
