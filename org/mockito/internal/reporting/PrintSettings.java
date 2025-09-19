package org.mockito.internal.reporting;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import org.mockito.ArgumentMatcher;
import org.mockito.internal.matchers.text.MatchersPrinter;
import org.mockito.internal.util.MockUtil;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.MatchableInvocation;
import org.mockito.mock.MockName;

public class PrintSettings {
   public static final int MAX_LINE_LENGTH = 45;
   private boolean multiline;
   private Set<String> withFullyQualifiedName = Collections.emptySet();
   private List<Integer> withTypeInfo = new LinkedList();

   public static PrintSettings verboseMatchers(Integer... var0) {
      PrintSettings var1 = new PrintSettings();
      var1.setMatchersToBeDescribedWithExtraTypeInfo(var0);
      return var1;
   }

   public boolean extraTypeInfoFor(int var1) {
      return this.withTypeInfo.contains(var1);
   }

   public boolean fullyQualifiedNameFor(String var1) {
      return this.withFullyQualifiedName.contains(var1);
   }

   public boolean isMultiline() {
      return this.multiline;
   }

   public String print(List<ArgumentMatcher> var1, Invocation var2) {
      MatchersPrinter var3 = new MatchersPrinter();
      MockName var4 = MockUtil.getMockName(var2.getMock());
      String var5 = var2.getMethod().getName();
      StringBuilder var7 = new StringBuilder();
      var7.append(var4);
      var7.append(".");
      var7.append(var5);
      String var8 = var7.toString();
      var5 = var3.getArgumentsLine(var1, this);
      StringBuilder var10 = new StringBuilder();
      var10.append(var8);
      var10.append(var5);
      String var11 = var10.toString();
      if (this.isMultiline() || !var1.isEmpty() && var11.length() > 45) {
         String var6 = var3.getArgumentsBlock(var1, this);
         StringBuilder var9 = new StringBuilder();
         var9.append(var8);
         var9.append(var6);
         return var9.toString();
      } else {
         return var11;
      }
   }

   public String print(Invocation var1) {
      return this.print(var1.getArgumentsAsMatchers(), var1);
   }

   public String print(MatchableInvocation var1) {
      return this.print(var1.getMatchers(), var1.getInvocation());
   }

   public void setMatchersToBeDescribedWithExtraTypeInfo(Integer[] var1) {
      this.withTypeInfo = Arrays.asList(var1);
   }

   public void setMatchersToBeDescribedWithFullName(Set<String> var1) {
      this.withFullyQualifiedName = var1;
   }

   public void setMultiline(boolean var1) {
      this.multiline = var1;
   }
}
