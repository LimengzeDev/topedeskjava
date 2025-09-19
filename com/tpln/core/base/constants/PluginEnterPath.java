package com.tpln.core.base.constants;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0018\u0010\u0003\u001a\u00020\u0004X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u00020\u0004X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"},
   d2 = {"Lcom/tpln/core/base/constants/PluginEnterPath;", "", "(Ljava/lang/String;I)V", "enterActivityPath", "", "getEnterActivityPath", "()Ljava/lang/String;", "setEnterActivityPath", "(Ljava/lang/String;)V", "packageName", "getPackageName", "setPackageName", "GROWTHPARADISE", "GROWTHPARADISESEA", "GROWTHSPACE", "ETP", "GRINDINGEARS", "ENSPRINT", "AUDIOVISUAL", "DUB", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public enum PluginEnterPath {
   private static final PluginEnterPath[] $VALUES = $values();
   AUDIOVISUAL,
   DUB,
   ENSPRINT,
   ETP,
   GRINDINGEARS,
   GROWTHPARADISE,
   GROWTHPARADISESEA,
   GROWTHSPACE;

   // $FF: synthetic method
   private static final PluginEnterPath[] $values() {
      return new PluginEnterPath[]{GROWTHPARADISE, GROWTHPARADISESEA, GROWTHSPACE, ETP, GRINDINGEARS, ENSPRINT, AUDIOVISUAL, DUB};
   }

   private PluginEnterPath() {
   }

   // $FF: synthetic method
   public PluginEnterPath(DefaultConstructorMarker var3) {
      this();
   }

   public abstract String getEnterActivityPath();

   public abstract String getPackageName();

   public abstract void setEnterActivityPath(String var1);

   public abstract void setPackageName(String var1);

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0001\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007¨\u0006\u000b"},
      d2 = {"Lcom/tpln/core/base/constants/PluginEnterPath$AUDIOVISUAL;", "Lcom/tpln/core/base/constants/PluginEnterPath;", "enterActivityPath", "", "getEnterActivityPath", "()Ljava/lang/String;", "setEnterActivityPath", "(Ljava/lang/String;)V", "packageName", "getPackageName", "setPackageName", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   static final class AUDIOVISUAL extends PluginEnterPath {
      private String enterActivityPath = "com.tpln.tpaudiovisual.example.AudiovisualActivity";
      private String packageName = "com.tpln.plugin.en_audiovisual";

      AUDIOVISUAL(String var1, int var2) {
         super((DefaultConstructorMarker)null);
      }

      public String getEnterActivityPath() {
         return this.enterActivityPath;
      }

      public String getPackageName() {
         return this.packageName;
      }

      public void setEnterActivityPath(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.enterActivityPath = var1;
      }

      public void setPackageName(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.packageName = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0001\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007¨\u0006\u000b"},
      d2 = {"Lcom/tpln/core/base/constants/PluginEnterPath$DUB;", "Lcom/tpln/core/base/constants/PluginEnterPath;", "enterActivityPath", "", "getEnterActivityPath", "()Ljava/lang/String;", "setEnterActivityPath", "(Ljava/lang/String;)V", "packageName", "getPackageName", "setPackageName", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   static final class DUB extends PluginEnterPath {
      private String enterActivityPath = "com.tpln.dub.example.DubMainActivity";
      private String packageName = "com.tpln.plugin.dub";

      DUB(String var1, int var2) {
         super((DefaultConstructorMarker)null);
      }

      public String getEnterActivityPath() {
         return this.enterActivityPath;
      }

      public String getPackageName() {
         return this.packageName;
      }

      public void setEnterActivityPath(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.enterActivityPath = var1;
      }

      public void setPackageName(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.packageName = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0001\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007¨\u0006\u000b"},
      d2 = {"Lcom/tpln/core/base/constants/PluginEnterPath$ENSPRINT;", "Lcom/tpln/core/base/constants/PluginEnterPath;", "enterActivityPath", "", "getEnterActivityPath", "()Ljava/lang/String;", "setEnterActivityPath", "(Ljava/lang/String;)V", "packageName", "getPackageName", "setPackageName", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   static final class ENSPRINT extends PluginEnterPath {
      private String enterActivityPath = "com.tpln.ensprint.example.AudiovisualActivity";
      private String packageName = "com.tpln.plugin.ensprint";

      ENSPRINT(String var1, int var2) {
         super((DefaultConstructorMarker)null);
      }

      public String getEnterActivityPath() {
         return this.enterActivityPath;
      }

      public String getPackageName() {
         return this.packageName;
      }

      public void setEnterActivityPath(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.enterActivityPath = var1;
      }

      public void setPackageName(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.packageName = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0001\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007¨\u0006\u000b"},
      d2 = {"Lcom/tpln/core/base/constants/PluginEnterPath$ETP;", "Lcom/tpln/core/base/constants/PluginEnterPath;", "enterActivityPath", "", "getEnterActivityPath", "()Ljava/lang/String;", "setEnterActivityPath", "(Ljava/lang/String;)V", "packageName", "getPackageName", "setPackageName", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   static final class ETP extends PluginEnterPath {
      private String enterActivityPath = "com.tpln.tpetp.example.EtpActivity";
      private String packageName = "com.tpln.plugin.etp";

      ETP(String var1, int var2) {
         super((DefaultConstructorMarker)null);
      }

      public String getEnterActivityPath() {
         return this.enterActivityPath;
      }

      public String getPackageName() {
         return this.packageName;
      }

      public void setEnterActivityPath(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.enterActivityPath = var1;
      }

      public void setPackageName(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.packageName = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0001\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007¨\u0006\u000b"},
      d2 = {"Lcom/tpln/core/base/constants/PluginEnterPath$GRINDINGEARS;", "Lcom/tpln/core/base/constants/PluginEnterPath;", "enterActivityPath", "", "getEnterActivityPath", "()Ljava/lang/String;", "setEnterActivityPath", "(Ljava/lang/String;)V", "packageName", "getPackageName", "setPackageName", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   static final class GRINDINGEARS extends PluginEnterPath {
      private String enterActivityPath = "com.tpln.tpgrindingears.example.GrindingearsActivity";
      private String packageName = "com.tpln.plugin.grindingears";

      GRINDINGEARS(String var1, int var2) {
         super((DefaultConstructorMarker)null);
      }

      public String getEnterActivityPath() {
         return this.enterActivityPath;
      }

      public String getPackageName() {
         return this.packageName;
      }

      public void setEnterActivityPath(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.enterActivityPath = var1;
      }

      public void setPackageName(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.packageName = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0001\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007¨\u0006\u000b"},
      d2 = {"Lcom/tpln/core/base/constants/PluginEnterPath$GROWTHPARADISE;", "Lcom/tpln/core/base/constants/PluginEnterPath;", "enterActivityPath", "", "getEnterActivityPath", "()Ljava/lang/String;", "setEnterActivityPath", "(Ljava/lang/String;)V", "packageName", "getPackageName", "setPackageName", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   static final class GROWTHPARADISE extends PluginEnterPath {
      private String enterActivityPath = "com.tope.cocosengine.GameStartActivity";
      private String packageName = "com.tpln.plugin.growth";

      GROWTHPARADISE(String var1, int var2) {
         super((DefaultConstructorMarker)null);
      }

      public String getEnterActivityPath() {
         return this.enterActivityPath;
      }

      public String getPackageName() {
         return this.packageName;
      }

      public void setEnterActivityPath(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.enterActivityPath = var1;
      }

      public void setPackageName(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.packageName = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0001\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007¨\u0006\u000b"},
      d2 = {"Lcom/tpln/core/base/constants/PluginEnterPath$GROWTHPARADISESEA;", "Lcom/tpln/core/base/constants/PluginEnterPath;", "enterActivityPath", "", "getEnterActivityPath", "()Ljava/lang/String;", "setEnterActivityPath", "(Ljava/lang/String;)V", "packageName", "getPackageName", "setPackageName", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   static final class GROWTHPARADISESEA extends PluginEnterPath {
      private String enterActivityPath = "com.tope.cocosengine.GameStartActivity";
      private String packageName = "com.tpln.plugin.growthSea";

      GROWTHPARADISESEA(String var1, int var2) {
         super((DefaultConstructorMarker)null);
      }

      public String getEnterActivityPath() {
         return this.enterActivityPath;
      }

      public String getPackageName() {
         return this.packageName;
      }

      public void setEnterActivityPath(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.enterActivityPath = var1;
      }

      public void setPackageName(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.packageName = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0001\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007¨\u0006\u000b"},
      d2 = {"Lcom/tpln/core/base/constants/PluginEnterPath$GROWTHSPACE;", "Lcom/tpln/core/base/constants/PluginEnterPath;", "enterActivityPath", "", "getEnterActivityPath", "()Ljava/lang/String;", "setEnterActivityPath", "(Ljava/lang/String;)V", "packageName", "getPackageName", "setPackageName", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   static final class GROWTHSPACE extends PluginEnterPath {
      private String enterActivityPath = "com.tope.engine.GameMainActivity";
      private String packageName = "com.tpln.plugin.growthSpace";

      GROWTHSPACE(String var1, int var2) {
         super((DefaultConstructorMarker)null);
      }

      public String getEnterActivityPath() {
         return this.enterActivityPath;
      }

      public String getPackageName() {
         return this.packageName;
      }

      public void setEnterActivityPath(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.enterActivityPath = var1;
      }

      public void setPackageName(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.packageName = var1;
      }
   }
}
