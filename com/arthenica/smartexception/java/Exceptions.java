package com.arthenica.smartexception.java;

import com.arthenica.smartexception.AbstractExceptions;
import com.arthenica.smartexception.ClassLoader;
import com.arthenica.smartexception.PackageLoader;
import com.arthenica.smartexception.StackTraceElementSerializer;
import com.arthenica.smartexception.ThrowableWrapper;
import java.util.Set;

public class Exceptions {
   static ClassLoader classLoader = new JavaClassLoader();
   static PackageLoader packageLoader = new JavaPackageLoader();

   static {
      AbstractExceptions.setStackTraceElementSerializer(new JavaStackTraceElementSerializer());
   }

   public static void clearGroupPackages() {
      AbstractExceptions.clearGroupPackages();
   }

   public static void clearIgnorePackages() {
      AbstractExceptions.clearIgnorePackages();
   }

   public static void clearRootPackages() {
      AbstractExceptions.clearRootPackages();
   }

   public static boolean containsCause(Throwable var0, Class<?> var1) {
      return AbstractExceptions.containsCause(var0, var1);
   }

   public static boolean containsCause(Throwable var0, Class<?> var1, String var2) {
      return AbstractExceptions.containsCause(var0, var1, var2);
   }

   public static String getAllMessages(Throwable var0) {
      return AbstractExceptions.getAllMessages(var0);
   }

   public static Throwable getCause(Throwable var0) {
      return AbstractExceptions.getCause(var0);
   }

   public static Throwable getCause(Throwable var0, int var1) {
      return AbstractExceptions.getCause(var0, var1);
   }

   public static boolean getIgnoreAllCauses() {
      return AbstractExceptions.getIgnoreAllCauses();
   }

   public static boolean getPrintSuppressedExceptions() {
      return AbstractExceptions.getPrintSuppressedExceptions();
   }

   public static StackTraceElementSerializer getStackTraceElementSerializer() {
      return AbstractExceptions.getStackTraceElementSerializer();
   }

   public static String getStackTraceString(Throwable var0) {
      return AbstractExceptions.getStackTraceString(new ThrowableWrapper(var0));
   }

   public static String getStackTraceString(Throwable var0, int var1) {
      return AbstractExceptions.getStackTraceString(new ThrowableWrapper(var0), var1);
   }

   public static String getStackTraceString(Throwable var0, int var1, boolean var2) {
      return AbstractExceptions.getStackTraceString(new ThrowableWrapper(var0), var1, var2);
   }

   public static String getStackTraceString(Throwable var0, int var1, boolean var2, boolean var3) {
      return AbstractExceptions.getStackTraceString(new ThrowableWrapper(var0), var1, var2, var3);
   }

   public static String getStackTraceString(Throwable var0, int var1, boolean var2, boolean var3, boolean var4) {
      return AbstractExceptions.getStackTraceString(new ThrowableWrapper(var0), var1, var2, var3, var4);
   }

   public static String getStackTraceString(Throwable var0, String var1) {
      return AbstractExceptions.getStackTraceString(new ThrowableWrapper(var0), var1);
   }

   public static String getStackTraceString(Throwable var0, String var1, String var2) {
      return AbstractExceptions.getStackTraceString(new ThrowableWrapper(var0), var1, var2);
   }

   public static String getStackTraceString(Throwable var0, Set<String> var1, Set<String> var2, Set<String> var3) {
      return AbstractExceptions.getStackTraceString(new ThrowableWrapper(var0), var1, var2, var3);
   }

   public static String getStackTraceString(Throwable var0, Set<String> var1, Set<String> var2, Set<String> var3, boolean var4) {
      return AbstractExceptions.getStackTraceString(new ThrowableWrapper(var0), var1, var2, var3, var4);
   }

   public static String getStackTraceString(Throwable var0, Set<String> var1, Set<String> var2, Set<String> var3, boolean var4, boolean var5) {
      return AbstractExceptions.getStackTraceString(new ThrowableWrapper(var0), var1, var2, var3, var4, var5);
   }

   public static String getStackTraceString(Throwable var0, Set<String> var1, Set<String> var2, Set<String> var3, boolean var4, boolean var5, boolean var6) {
      return AbstractExceptions.getStackTraceString(new ThrowableWrapper(var0), var1, var2, var3, var4, var5, var6);
   }

   public static String getStackTraceString(Throwable var0, boolean var1) {
      return AbstractExceptions.getStackTraceString(new ThrowableWrapper(var0), var1);
   }

   public static boolean isPrintPackageInformation() {
      return AbstractExceptions.isPrintPackageInformation();
   }

   public static void registerGroupPackage(String var0) {
      AbstractExceptions.registerGroupPackage(var0);
   }

   public static void registerIgnorePackage(String var0, boolean var1) {
      AbstractExceptions.registerIgnorePackage(var0, var1);
   }

   public static void registerRootPackage(String var0) {
      AbstractExceptions.registerRootPackage(var0);
   }

   public static Throwable searchCause(Throwable var0, Class<?> var1) {
      return AbstractExceptions.searchCause(var0, var1);
   }

   public static Throwable searchCause(Throwable var0, Class<?> var1, int var2) {
      return AbstractExceptions.searchCause(var0, var1, var2);
   }

   public static Throwable searchCause(Throwable var0, Class<?> var1, String var2) {
      return AbstractExceptions.searchCause(var0, var1, var2);
   }

   public static Throwable searchCause(Throwable var0, Class<?> var1, String var2, int var3) {
      return AbstractExceptions.searchCause(var0, var1, var2, var3);
   }

   public static void setIgnoreAllCauses(boolean var0) {
      AbstractExceptions.setIgnoreAllCauses(var0);
   }

   public static void setPrintPackageInformation(boolean var0) {
      AbstractExceptions.setPrintPackageInformation(var0);
   }

   public static void setPrintSuppressedExceptions(boolean var0) {
      AbstractExceptions.setPrintSuppressedExceptions(var0);
   }

   public static void setStackTraceElementSerializer(StackTraceElementSerializer var0) {
      AbstractExceptions.setStackTraceElementSerializer(var0);
   }
}
