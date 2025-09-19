package com.alibaba.android.arouter.facade.model;

import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.enums.RouteType;
import java.util.Map;
import javax.lang.model.element.Element;

public class RouteMeta {
   private Class<?> destination;
   private int extra;
   private String group;
   private Map<String, Autowired> injectConfig;
   private String name;
   private Map<String, Integer> paramsType;
   private String path;
   private int priority;
   private Element rawType;
   private RouteType type;

   public RouteMeta() {
      this.priority = -1;
   }

   public RouteMeta(Route var1, Class<?> var2, RouteType var3) {
      this(var3, (Element)null, var2, var1.name(), var1.path(), var1.group(), (Map)null, var1.priority(), var1.extras());
   }

   public RouteMeta(Route var1, Element var2, RouteType var3, Map<String, Integer> var4) {
      this(var3, var2, (Class)null, var1.name(), var1.path(), var1.group(), var4, var1.priority(), var1.extras());
   }

   public RouteMeta(RouteType var1, Element var2, Class<?> var3, String var4, String var5, String var6, Map<String, Integer> var7, int var8, int var9) {
      this.priority = -1;
      this.type = var1;
      this.name = var4;
      this.destination = var3;
      this.rawType = var2;
      this.path = var5;
      this.group = var6;
      this.paramsType = var7;
      this.priority = var8;
      this.extra = var9;
   }

   public static RouteMeta build(RouteType var0, Class<?> var1, String var2, String var3, int var4, int var5) {
      return new RouteMeta(var0, (Element)null, var1, (String)null, var2, var3, (Map)null, var4, var5);
   }

   public static RouteMeta build(RouteType var0, Class<?> var1, String var2, String var3, Map<String, Integer> var4, int var5, int var6) {
      return new RouteMeta(var0, (Element)null, var1, (String)null, var2, var3, var4, var5, var6);
   }

   public Class<?> getDestination() {
      return this.destination;
   }

   public int getExtra() {
      return this.extra;
   }

   public String getGroup() {
      return this.group;
   }

   public Map<String, Autowired> getInjectConfig() {
      return this.injectConfig;
   }

   public String getName() {
      return this.name;
   }

   public Map<String, Integer> getParamsType() {
      return this.paramsType;
   }

   public String getPath() {
      return this.path;
   }

   public int getPriority() {
      return this.priority;
   }

   public Element getRawType() {
      return this.rawType;
   }

   public RouteType getType() {
      return this.type;
   }

   public RouteMeta setDestination(Class<?> var1) {
      this.destination = var1;
      return this;
   }

   public RouteMeta setExtra(int var1) {
      this.extra = var1;
      return this;
   }

   public RouteMeta setGroup(String var1) {
      this.group = var1;
      return this;
   }

   public void setInjectConfig(Map<String, Autowired> var1) {
      this.injectConfig = var1;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public RouteMeta setParamsType(Map<String, Integer> var1) {
      this.paramsType = var1;
      return this;
   }

   public RouteMeta setPath(String var1) {
      this.path = var1;
      return this;
   }

   public RouteMeta setPriority(int var1) {
      this.priority = var1;
      return this;
   }

   public RouteMeta setRawType(Element var1) {
      this.rawType = var1;
      return this;
   }

   public RouteMeta setType(RouteType var1) {
      this.type = var1;
      return this;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("RouteMeta{type=");
      var1.append(this.type);
      var1.append(", rawType=");
      var1.append(this.rawType);
      var1.append(", destination=");
      var1.append(this.destination);
      var1.append(", path='");
      var1.append(this.path);
      var1.append('\'');
      var1.append(", group='");
      var1.append(this.group);
      var1.append('\'');
      var1.append(", priority=");
      var1.append(this.priority);
      var1.append(", extra=");
      var1.append(this.extra);
      var1.append(", paramsType=");
      var1.append(this.paramsType);
      var1.append(", name='");
      var1.append(this.name);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
