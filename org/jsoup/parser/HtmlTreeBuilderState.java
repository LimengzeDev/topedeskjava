package org.jsoup.parser;

import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.helper.StringUtil;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.FormElement;
import org.jsoup.nodes.Node;

enum HtmlTreeBuilderState {
   private static final HtmlTreeBuilderState[] $VALUES;
   AfterAfterBody,
   AfterAfterFrameset,
   AfterBody,
   AfterFrameset,
   AfterHead,
   BeforeHead,
   BeforeHtml,
   ForeignContent,
   InBody,
   InCaption,
   InCell,
   InColumnGroup,
   InFrameset,
   InHead,
   InHeadNoscript,
   InRow,
   InSelect,
   InSelectInTable,
   InTable,
   InTableBody,
   InTableText,
   Initial,
   Text;

   private static String nullString;

   static {
      HtmlTreeBuilderState var3 = new HtmlTreeBuilderState("Initial", 0) {
         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (HtmlTreeBuilderState.isWhitespace(var1)) {
               return true;
            } else {
               if (var1.isComment()) {
                  var2.insert(var1.asComment());
               } else {
                  if (!var1.isDoctype()) {
                     var2.transition(BeforeHtml);
                     return var2.process(var1);
                  }

                  Token.Doctype var3 = var1.asDoctype();
                  DocumentType var4 = new DocumentType(var2.settings.normalizeTag(var3.getName()), var3.getPublicIdentifier(), var3.getSystemIdentifier());
                  var4.setPubSysKey(var3.getPubSysKey());
                  var2.getDocument().appendChild(var4);
                  if (var3.isForceQuirks()) {
                     var2.getDocument().quirksMode(Document.QuirksMode.quirks);
                  }

                  var2.transition(BeforeHtml);
               }

               return true;
            }
         }
      };
      Initial = var3;
      HtmlTreeBuilderState var17 = new HtmlTreeBuilderState("BeforeHtml", 1) {
         private boolean anythingElse(Token var1, HtmlTreeBuilder var2) {
            var2.insertStartTag("html");
            var2.transition(BeforeHead);
            return var2.process(var1);
         }

         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (var1.isDoctype()) {
               var2.error(this);
               return false;
            } else {
               if (var1.isComment()) {
                  var2.insert(var1.asComment());
               } else {
                  if (HtmlTreeBuilderState.isWhitespace(var1)) {
                     return true;
                  }

                  if (!var1.isStartTag() || !var1.asStartTag().normalName().equals("html")) {
                     if (var1.isEndTag() && StringUtil.in(var1.asEndTag().normalName(), "head", "body", "html", "br")) {
                        return this.anythingElse(var1, var2);
                     } else if (var1.isEndTag()) {
                        var2.error(this);
                        return false;
                     } else {
                        return this.anythingElse(var1, var2);
                     }
                  }

                  var2.insert(var1.asStartTag());
                  var2.transition(BeforeHead);
               }

               return true;
            }
         }
      };
      BeforeHtml = var17;
      HtmlTreeBuilderState var10 = new HtmlTreeBuilderState("BeforeHead", 2) {
         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (HtmlTreeBuilderState.isWhitespace(var1)) {
               return true;
            } else {
               if (var1.isComment()) {
                  var2.insert(var1.asComment());
               } else {
                  if (var1.isDoctype()) {
                     var2.error(this);
                     return false;
                  }

                  if (var1.isStartTag() && var1.asStartTag().normalName().equals("html")) {
                     return InBody.process(var1, var2);
                  }

                  if (!var1.isStartTag() || !var1.asStartTag().normalName().equals("head")) {
                     if (var1.isEndTag() && StringUtil.in(var1.asEndTag().normalName(), "head", "body", "html", "br")) {
                        var2.processStartTag("head");
                        return var2.process(var1);
                     }

                     if (var1.isEndTag()) {
                        var2.error(this);
                        return false;
                     }

                     var2.processStartTag("head");
                     return var2.process(var1);
                  }

                  var2.setHeadElement(var2.insert(var1.asStartTag()));
                  var2.transition(InHead);
               }

               return true;
            }
         }
      };
      BeforeHead = var10;
      HtmlTreeBuilderState var18 = new HtmlTreeBuilderState("InHead", 3) {
         private boolean anythingElse(Token var1, TreeBuilder var2) {
            var2.processEndTag("head");
            return var2.process(var1);
         }

         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (HtmlTreeBuilderState.isWhitespace(var1)) {
               var2.insert(var1.asCharacter());
               return true;
            } else {
               int var3 = null.$SwitchMap$org$jsoup$parser$Token$TokenType[var1.type.ordinal()];
               if (var3 != 1) {
                  if (var3 == 2) {
                     var2.error(this);
                     return false;
                  }

                  String var4;
                  if (var3 != 3) {
                     if (var3 != 4) {
                        return this.anythingElse(var1, var2);
                     }

                     var4 = var1.asEndTag().normalName();
                     if (!var4.equals("head")) {
                        if (StringUtil.in(var4, "body", "html", "br")) {
                           return this.anythingElse(var1, var2);
                        }

                        var2.error(this);
                        return false;
                     }

                     var2.pop();
                     var2.transition(AfterHead);
                  } else {
                     Token.StartTag var5 = var1.asStartTag();
                     var4 = var5.normalName();
                     if (var4.equals("html")) {
                        return InBody.process(var1, var2);
                     }

                     if (StringUtil.in(var4, "base", "basefont", "bgsound", "command", "link")) {
                        Element var6 = var2.insertEmpty(var5);
                        if (var4.equals("base") && var6.hasAttr("href")) {
                           var2.maybeSetBaseUri(var6);
                        }
                     } else if (var4.equals("meta")) {
                        var2.insertEmpty(var5);
                     } else if (var4.equals("title")) {
                        HtmlTreeBuilderState.handleRcData(var5, var2);
                     } else if (StringUtil.in(var4, "noframes", "style")) {
                        HtmlTreeBuilderState.handleRawtext(var5, var2);
                     } else if (var4.equals("noscript")) {
                        var2.insert(var5);
                        var2.transition(InHeadNoscript);
                     } else {
                        if (!var4.equals("script")) {
                           if (var4.equals("head")) {
                              var2.error(this);
                              return false;
                           }

                           return this.anythingElse(var1, var2);
                        }

                        var2.tokeniser.transition(TokeniserState.ScriptData);
                        var2.markInsertionMode();
                        var2.transition(Text);
                        var2.insert(var5);
                     }
                  }
               } else {
                  var2.insert(var1.asComment());
               }

               return true;
            }
         }
      };
      InHead = var18;
      HtmlTreeBuilderState var12 = new HtmlTreeBuilderState("InHeadNoscript", 4) {
         private boolean anythingElse(Token var1, HtmlTreeBuilder var2) {
            var2.error(this);
            var2.insert((new Token.Character()).data(var1.toString()));
            return true;
         }

         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (var1.isDoctype()) {
               var2.error(this);
            } else {
               if (var1.isStartTag() && var1.asStartTag().normalName().equals("html")) {
                  return var2.process(var1, InBody);
               }

               if (!var1.isEndTag() || !var1.asEndTag().normalName().equals("noscript")) {
                  if (HtmlTreeBuilderState.isWhitespace(var1) || var1.isComment() || var1.isStartTag() && StringUtil.in(var1.asStartTag().normalName(), "basefont", "bgsound", "link", "meta", "noframes", "style")) {
                     return var2.process(var1, InHead);
                  }

                  if (var1.isEndTag() && var1.asEndTag().normalName().equals("br")) {
                     return this.anythingElse(var1, var2);
                  }

                  if ((!var1.isStartTag() || !StringUtil.in(var1.asStartTag().normalName(), "head", "noscript")) && !var1.isEndTag()) {
                     return this.anythingElse(var1, var2);
                  }

                  var2.error(this);
                  return false;
               }

               var2.pop();
               var2.transition(InHead);
            }

            return true;
         }
      };
      InHeadNoscript = var12;
      HtmlTreeBuilderState var11 = new HtmlTreeBuilderState("AfterHead", 5) {
         private boolean anythingElse(Token var1, HtmlTreeBuilder var2) {
            var2.processStartTag("body");
            var2.framesetOk(true);
            return var2.process(var1);
         }

         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (HtmlTreeBuilderState.isWhitespace(var1)) {
               var2.insert(var1.asCharacter());
            } else if (var1.isComment()) {
               var2.insert(var1.asComment());
            } else if (var1.isDoctype()) {
               var2.error(this);
            } else if (var1.isStartTag()) {
               Token.StartTag var3 = var1.asStartTag();
               String var4 = var3.normalName();
               if (var4.equals("html")) {
                  return var2.process(var1, InBody);
               }

               if (var4.equals("body")) {
                  var2.insert(var3);
                  var2.framesetOk(false);
                  var2.transition(InBody);
               } else if (var4.equals("frameset")) {
                  var2.insert(var3);
                  var2.transition(InFrameset);
               } else if (StringUtil.in(var4, "base", "basefont", "bgsound", "link", "meta", "noframes", "script", "style", "title")) {
                  var2.error(this);
                  Element var5 = var2.getHeadElement();
                  var2.push(var5);
                  var2.process(var1, InHead);
                  var2.removeFromStack(var5);
               } else {
                  if (var4.equals("head")) {
                     var2.error(this);
                     return false;
                  }

                  this.anythingElse(var1, var2);
               }
            } else if (var1.isEndTag()) {
               if (!StringUtil.in(var1.asEndTag().normalName(), "body", "html")) {
                  var2.error(this);
                  return false;
               }

               this.anythingElse(var1, var2);
            } else {
               this.anythingElse(var1, var2);
            }

            return true;
         }
      };
      AfterHead = var11;
      HtmlTreeBuilderState var6 = new HtmlTreeBuilderState("InBody", 6) {
         boolean anyOtherEndTag(Token var1, HtmlTreeBuilder var2) {
            String var5 = var2.settings.normalizeTag(var1.asEndTag().name());
            ArrayList var6 = var2.getStack();

            for(int var3 = var6.size() - 1; var3 >= 0; --var3) {
               Element var4 = (Element)var6.get(var3);
               if (var4.nodeName().equals(var5)) {
                  var2.generateImpliedEndTags(var5);
                  if (!var5.equals(var2.currentElement().nodeName())) {
                     var2.error(this);
                  }

                  var2.popStackToClose(var5);
                  break;
               }

               if (var2.isSpecial(var4)) {
                  var2.error(this);
                  return false;
               }
            }

            return true;
         }

         boolean process(Token var1, HtmlTreeBuilder var2) {
            int var3 = null.$SwitchMap$org$jsoup$parser$Token$TokenType[var1.type.ordinal()];
            if (var3 != 1) {
               if (var3 == 2) {
                  var2.error(this);
                  return false;
               }

               Element var30;
               if (var3 != 3) {
                  if (var3 != 4) {
                     if (var3 == 5) {
                        Token.Character var21 = var1.asCharacter();
                        if (var21.getData().equals(HtmlTreeBuilderState.nullString)) {
                           var2.error(this);
                           return false;
                        }

                        if (var2.framesetOk() && HtmlTreeBuilderState.isWhitespace((Token)var21)) {
                           var2.reconstructFormattingElements();
                           var2.insert(var21);
                        } else {
                           var2.reconstructFormattingElements();
                           var2.insert(var21);
                           var2.framesetOk(false);
                        }
                     }
                  } else {
                     Token.EndTag var26 = var1.asEndTag();
                     String var13 = var26.normalName();
                     if (StringUtil.inSorted(var13, HtmlTreeBuilderState.Constants.InBodyEndAdoptionFormatters)) {
                        for(var3 = 0; var3 < 8; ++var3) {
                           Element var14 = var2.getActiveFormattingElement(var13);
                           if (var14 == null) {
                              return this.anyOtherEndTag(var1, var2);
                           }

                           if (!var2.onStack(var14)) {
                              var2.error(this);
                              var2.removeFromActiveFormattingElements(var14);
                              return true;
                           }

                           if (!var2.inScope(var14.nodeName())) {
                              var2.error(this);
                              return false;
                           }

                           if (var2.currentElement() != var14) {
                              var2.error(this);
                           }

                           ArrayList var10 = var2.getStack();
                           int var7 = var10.size();
                           Element var11 = null;
                           int var5 = 0;

                           Element var28;
                           label493: {
                              for(boolean var6 = false; var5 < var7 && var5 < 64; var11 = var28) {
                                 var30 = (Element)var10.get(var5);
                                 boolean var4;
                                 if (var30 == var14) {
                                    var28 = (Element)var10.get(var5 - 1);
                                    var4 = true;
                                 } else {
                                    var4 = var6;
                                    var28 = var11;
                                    if (var6) {
                                       var4 = var6;
                                       var28 = var11;
                                       if (var2.isSpecial(var30)) {
                                          var28 = var30;
                                          break label493;
                                       }
                                    }
                                 }

                                 ++var5;
                                 var6 = var4;
                              }

                              var28 = null;
                           }

                           if (var28 == null) {
                              var2.popStackToClose(var14.nodeName());
                              var2.removeFromActiveFormattingElements(var14);
                              return true;
                           }

                           Element var31 = var28;
                           Element var12 = var28;

                           int var22;
                           for(var22 = 0; var22 < 3; var31 = var30) {
                              var30 = var31;
                              if (var2.onStack(var31)) {
                                 var30 = var2.aboveOnStack(var31);
                              }

                              if (!var2.isInActiveFormattingElements(var30)) {
                                 var2.removeFromStack(var30);
                              } else {
                                 if (var30 == var14) {
                                    break;
                                 }

                                 var31 = new Element(Tag.valueOf(var30.nodeName(), ParseSettings.preserveCase), var2.getBaseUri());
                                 var2.replaceActiveFormattingElement(var30, var31);
                                 var2.replaceOnStack(var30, var31);
                                 if (var12.parent() != null) {
                                    var12.remove();
                                 }

                                 var31.appendChild(var12);
                                 var30 = var31;
                                 var12 = var31;
                              }

                              ++var22;
                           }

                           if (StringUtil.inSorted(var11.nodeName(), HtmlTreeBuilderState.Constants.InBodyEndTableFosters)) {
                              if (var12.parent() != null) {
                                 var12.remove();
                              }

                              var2.insertInFosterParent(var12);
                           } else {
                              if (var12.parent() != null) {
                                 var12.remove();
                              }

                              var11.appendChild(var12);
                           }

                           var31 = new Element(var14.tag(), var2.getBaseUri());
                           var31.attributes().addAll(var14.attributes());
                           Node[] var32 = (Node[])var28.childNodes().toArray(new Node[var28.childNodeSize()]);
                           var5 = var32.length;

                           for(var22 = 0; var22 < var5; ++var22) {
                              var31.appendChild(var32[var22]);
                           }

                           var28.appendChild(var31);
                           var2.removeFromActiveFormattingElements(var14);
                           var2.removeFromStack(var14);
                           var2.insertOnStackAfter(var28, var31);
                        }
                     } else if (StringUtil.inSorted(var13, HtmlTreeBuilderState.Constants.InBodyEndClosers)) {
                        if (!var2.inScope(var13)) {
                           var2.error(this);
                           return false;
                        }

                        var2.generateImpliedEndTags();
                        if (!var2.currentElement().nodeName().equals(var13)) {
                           var2.error(this);
                        }

                        var2.popStackToClose(var13);
                     } else {
                        if (var13.equals("span")) {
                           return this.anyOtherEndTag(var1, var2);
                        }

                        if (var13.equals("li")) {
                           if (!var2.inListItemScope(var13)) {
                              var2.error(this);
                              return false;
                           }

                           var2.generateImpliedEndTags(var13);
                           if (!var2.currentElement().nodeName().equals(var13)) {
                              var2.error(this);
                           }

                           var2.popStackToClose(var13);
                        } else if (var13.equals("body")) {
                           if (!var2.inScope("body")) {
                              var2.error(this);
                              return false;
                           }

                           var2.transition(AfterBody);
                        } else if (var13.equals("html")) {
                           if (var2.processEndTag("body")) {
                              return var2.process(var26);
                           }
                        } else if (var13.equals("form")) {
                           FormElement var23 = var2.getFormElement();
                           var2.setFormElement((FormElement)null);
                           if (var23 == null || !var2.inScope(var13)) {
                              var2.error(this);
                              return false;
                           }

                           var2.generateImpliedEndTags();
                           if (!var2.currentElement().nodeName().equals(var13)) {
                              var2.error(this);
                           }

                           var2.removeFromStack(var23);
                        } else if (var13.equals("p")) {
                           if (!var2.inButtonScope(var13)) {
                              var2.error(this);
                              var2.processStartTag(var13);
                              return var2.process(var26);
                           }

                           var2.generateImpliedEndTags(var13);
                           if (!var2.currentElement().nodeName().equals(var13)) {
                              var2.error(this);
                           }

                           var2.popStackToClose(var13);
                        } else if (StringUtil.inSorted(var13, HtmlTreeBuilderState.Constants.DdDt)) {
                           if (!var2.inScope(var13)) {
                              var2.error(this);
                              return false;
                           }

                           var2.generateImpliedEndTags(var13);
                           if (!var2.currentElement().nodeName().equals(var13)) {
                              var2.error(this);
                           }

                           var2.popStackToClose(var13);
                        } else if (StringUtil.inSorted(var13, HtmlTreeBuilderState.Constants.Headings)) {
                           if (!var2.inScope(HtmlTreeBuilderState.Constants.Headings)) {
                              var2.error(this);
                              return false;
                           }

                           var2.generateImpliedEndTags(var13);
                           if (!var2.currentElement().nodeName().equals(var13)) {
                              var2.error(this);
                           }

                           var2.popStackToClose(HtmlTreeBuilderState.Constants.Headings);
                        } else {
                           if (var13.equals("sarcasm")) {
                              return this.anyOtherEndTag(var1, var2);
                           }

                           if (!StringUtil.inSorted(var13, HtmlTreeBuilderState.Constants.InBodyStartApplets)) {
                              if (var13.equals("br")) {
                                 var2.error(this);
                                 var2.processStartTag("br");
                                 return false;
                              }

                              return this.anyOtherEndTag(var1, var2);
                           }

                           if (!var2.inScope("name")) {
                              if (!var2.inScope(var13)) {
                                 var2.error(this);
                                 return false;
                              }

                              var2.generateImpliedEndTags();
                              if (!var2.currentElement().nodeName().equals(var13)) {
                                 var2.error(this);
                              }

                              var2.popStackToClose(var13);
                              var2.clearFormattingElementsToLastMarker();
                           }
                        }
                     }
                  }
               } else {
                  Token.StartTag var8 = var1.asStartTag();
                  String var9 = var8.normalName();
                  Element var16;
                  if (var9.equals("a")) {
                     if (var2.getActiveFormattingElement("a") != null) {
                        var2.error(this);
                        var2.processEndTag("a");
                        var16 = var2.getFromStack("a");
                        if (var16 != null) {
                           var2.removeFromActiveFormattingElements(var16);
                           var2.removeFromStack(var16);
                        }
                     }

                     var2.reconstructFormattingElements();
                     var2.pushActiveFormattingElements(var2.insert(var8));
                  } else if (StringUtil.inSorted(var9, HtmlTreeBuilderState.Constants.InBodyStartEmptyFormatters)) {
                     var2.reconstructFormattingElements();
                     var2.insertEmpty(var8);
                     var2.framesetOk(false);
                  } else if (StringUtil.inSorted(var9, HtmlTreeBuilderState.Constants.InBodyStartPClosers)) {
                     if (var2.inButtonScope("p")) {
                        var2.processEndTag("p");
                     }

                     var2.insert(var8);
                  } else if (var9.equals("span")) {
                     var2.reconstructFormattingElements();
                     var2.insert(var8);
                  } else {
                     ArrayList var15;
                     if (var9.equals("li")) {
                        var2.framesetOk(false);
                        var15 = var2.getStack();

                        for(var3 = var15.size() - 1; var3 > 0; --var3) {
                           var30 = (Element)var15.get(var3);
                           if (var30.nodeName().equals("li")) {
                              var2.processEndTag("li");
                              break;
                           }

                           if (var2.isSpecial(var30) && !StringUtil.inSorted(var30.nodeName(), HtmlTreeBuilderState.Constants.InBodyStartLiBreakers)) {
                              break;
                           }
                        }

                        if (var2.inButtonScope("p")) {
                           var2.processEndTag("p");
                        }

                        var2.insert(var8);
                     } else {
                        Iterator var17;
                        Attribute var24;
                        if (var9.equals("html")) {
                           var2.error(this);
                           var16 = (Element)var2.getStack().get(0);
                           var17 = var8.getAttributes().iterator();

                           while(var17.hasNext()) {
                              var24 = (Attribute)var17.next();
                              if (!var16.hasAttr(var24.getKey())) {
                                 var16.attributes().put(var24);
                              }
                           }
                        } else {
                           if (StringUtil.inSorted(var9, HtmlTreeBuilderState.Constants.InBodyStartToHead)) {
                              return var2.process(var1, InHead);
                           }

                           if (!var9.equals("body")) {
                              ArrayList var27;
                              if (var9.equals("frameset")) {
                                 var2.error(this);
                                 var27 = var2.getStack();
                                 if (var27.size() == 1 || var27.size() > 2 && !((Element)var27.get(1)).nodeName().equals("body")) {
                                    return false;
                                 }

                                 if (!var2.framesetOk()) {
                                    return false;
                                 }

                                 var16 = (Element)var27.get(1);
                                 if (var16.parent() != null) {
                                    var16.remove();
                                 }

                                 while(var27.size() > 1) {
                                    var27.remove(var27.size() - 1);
                                 }

                                 var2.insert(var8);
                                 var2.transition(InFrameset);
                              } else if (StringUtil.inSorted(var9, HtmlTreeBuilderState.Constants.Headings)) {
                                 if (var2.inButtonScope("p")) {
                                    var2.processEndTag("p");
                                 }

                                 if (StringUtil.inSorted(var2.currentElement().nodeName(), HtmlTreeBuilderState.Constants.Headings)) {
                                    var2.error(this);
                                    var2.pop();
                                 }

                                 var2.insert(var8);
                              } else if (StringUtil.inSorted(var9, HtmlTreeBuilderState.Constants.InBodyStartPreListing)) {
                                 if (var2.inButtonScope("p")) {
                                    var2.processEndTag("p");
                                 }

                                 var2.insert(var8);
                                 var2.reader.matchConsume("\n");
                                 var2.framesetOk(false);
                              } else if (var9.equals("form")) {
                                 if (var2.getFormElement() != null) {
                                    var2.error(this);
                                    return false;
                                 }

                                 if (var2.inButtonScope("p")) {
                                    var2.processEndTag("p");
                                 }

                                 var2.insertForm(var8, true);
                              } else if (StringUtil.inSorted(var9, HtmlTreeBuilderState.Constants.DdDt)) {
                                 var2.framesetOk(false);
                                 var27 = var2.getStack();

                                 for(var3 = var27.size() - 1; var3 > 0; --var3) {
                                    var16 = (Element)var27.get(var3);
                                    if (StringUtil.inSorted(var16.nodeName(), HtmlTreeBuilderState.Constants.DdDt)) {
                                       var2.processEndTag(var16.nodeName());
                                       break;
                                    }

                                    if (var2.isSpecial(var16) && !StringUtil.inSorted(var16.nodeName(), HtmlTreeBuilderState.Constants.InBodyStartLiBreakers)) {
                                       break;
                                    }
                                 }

                                 if (var2.inButtonScope("p")) {
                                    var2.processEndTag("p");
                                 }

                                 var2.insert(var8);
                              } else if (var9.equals("plaintext")) {
                                 if (var2.inButtonScope("p")) {
                                    var2.processEndTag("p");
                                 }

                                 var2.insert(var8);
                                 var2.tokeniser.transition(TokeniserState.PLAINTEXT);
                              } else if (var9.equals("button")) {
                                 if (var2.inButtonScope("button")) {
                                    var2.error(this);
                                    var2.processEndTag("button");
                                    var2.process(var8);
                                 } else {
                                    var2.reconstructFormattingElements();
                                    var2.insert(var8);
                                    var2.framesetOk(false);
                                 }
                              } else if (StringUtil.inSorted(var9, HtmlTreeBuilderState.Constants.Formatters)) {
                                 var2.reconstructFormattingElements();
                                 var2.pushActiveFormattingElements(var2.insert(var8));
                              } else if (var9.equals("nobr")) {
                                 var2.reconstructFormattingElements();
                                 if (var2.inScope("nobr")) {
                                    var2.error(this);
                                    var2.processEndTag("nobr");
                                    var2.reconstructFormattingElements();
                                 }

                                 var2.pushActiveFormattingElements(var2.insert(var8));
                              } else if (StringUtil.inSorted(var9, HtmlTreeBuilderState.Constants.InBodyStartApplets)) {
                                 var2.reconstructFormattingElements();
                                 var2.insert(var8);
                                 var2.insertMarkerToFormattingElements();
                                 var2.framesetOk(false);
                              } else if (var9.equals("table")) {
                                 if (var2.getDocument().quirksMode() != Document.QuirksMode.quirks && var2.inButtonScope("p")) {
                                    var2.processEndTag("p");
                                 }

                                 var2.insert(var8);
                                 var2.framesetOk(false);
                                 var2.transition(InTable);
                              } else if (var9.equals("input")) {
                                 var2.reconstructFormattingElements();
                                 if (!var2.insertEmpty(var8).attr("type").equalsIgnoreCase("hidden")) {
                                    var2.framesetOk(false);
                                 }
                              } else if (StringUtil.inSorted(var9, HtmlTreeBuilderState.Constants.InBodyStartMedia)) {
                                 var2.insertEmpty(var8);
                              } else if (var9.equals("hr")) {
                                 if (var2.inButtonScope("p")) {
                                    var2.processEndTag("p");
                                 }

                                 var2.insertEmpty(var8);
                                 var2.framesetOk(false);
                              } else if (var9.equals("image")) {
                                 if (var2.getFromStack("svg") == null) {
                                    return var2.process(var8.name("img"));
                                 }

                                 var2.insert(var8);
                              } else if (var9.equals("isindex")) {
                                 var2.error(this);
                                 if (var2.getFormElement() != null) {
                                    return false;
                                 }

                                 var2.processStartTag("form");
                                 if (var8.attributes.hasKey("action")) {
                                    var2.getFormElement().attr("action", var8.attributes.get("action"));
                                 }

                                 var2.processStartTag("hr");
                                 var2.processStartTag("label");
                                 String var18;
                                 if (var8.attributes.hasKey("prompt")) {
                                    var18 = var8.attributes.get("prompt");
                                 } else {
                                    var18 = "This is a searchable index. Enter search keywords: ";
                                 }

                                 var2.process((new Token.Character()).data(var18));
                                 Attributes var19 = new Attributes();
                                 Iterator var25 = var8.attributes.iterator();

                                 while(var25.hasNext()) {
                                    Attribute var29 = (Attribute)var25.next();
                                    if (!StringUtil.inSorted(var29.getKey(), HtmlTreeBuilderState.Constants.InBodyStartInputAttribs)) {
                                       var19.put(var29);
                                    }
                                 }

                                 var19.put("name", "isindex");
                                 var2.processStartTag("input", var19);
                                 var2.processEndTag("label");
                                 var2.processStartTag("hr");
                                 var2.processEndTag("form");
                              } else if (var9.equals("textarea")) {
                                 var2.insert(var8);
                                 var2.tokeniser.transition(TokeniserState.Rcdata);
                                 var2.markInsertionMode();
                                 var2.framesetOk(false);
                                 var2.transition(Text);
                              } else if (var9.equals("xmp")) {
                                 if (var2.inButtonScope("p")) {
                                    var2.processEndTag("p");
                                 }

                                 var2.reconstructFormattingElements();
                                 var2.framesetOk(false);
                                 HtmlTreeBuilderState.handleRawtext(var8, var2);
                              } else if (var9.equals("iframe")) {
                                 var2.framesetOk(false);
                                 HtmlTreeBuilderState.handleRawtext(var8, var2);
                              } else if (var9.equals("noembed")) {
                                 HtmlTreeBuilderState.handleRawtext(var8, var2);
                              } else if (var9.equals("select")) {
                                 var2.reconstructFormattingElements();
                                 var2.insert(var8);
                                 var2.framesetOk(false);
                                 HtmlTreeBuilderState var20 = var2.state();
                                 if (!var20.equals(InTable) && !var20.equals(InCaption) && !var20.equals(InTableBody) && !var20.equals(InRow) && !var20.equals(InCell)) {
                                    var2.transition(InSelect);
                                 } else {
                                    var2.transition(InSelectInTable);
                                 }
                              } else if (StringUtil.inSorted(var9, HtmlTreeBuilderState.Constants.InBodyStartOptions)) {
                                 if (var2.currentElement().nodeName().equals("option")) {
                                    var2.processEndTag("option");
                                 }

                                 var2.reconstructFormattingElements();
                                 var2.insert(var8);
                              } else if (StringUtil.inSorted(var9, HtmlTreeBuilderState.Constants.InBodyStartRuby)) {
                                 if (var2.inScope("ruby")) {
                                    var2.generateImpliedEndTags();
                                    if (!var2.currentElement().nodeName().equals("ruby")) {
                                       var2.error(this);
                                       var2.popStackToBefore("ruby");
                                    }

                                    var2.insert(var8);
                                 }
                              } else if (var9.equals("math")) {
                                 var2.reconstructFormattingElements();
                                 var2.insert(var8);
                              } else if (var9.equals("svg")) {
                                 var2.reconstructFormattingElements();
                                 var2.insert(var8);
                              } else {
                                 if (StringUtil.inSorted(var9, HtmlTreeBuilderState.Constants.InBodyStartDrop)) {
                                    var2.error(this);
                                    return false;
                                 }

                                 var2.reconstructFormattingElements();
                                 var2.insert(var8);
                              }
                           } else {
                              var2.error(this);
                              var15 = var2.getStack();
                              if (var15.size() == 1 || var15.size() > 2 && !((Element)var15.get(1)).nodeName().equals("body")) {
                                 return false;
                              }

                              var2.framesetOk(false);
                              var16 = (Element)var15.get(1);
                              var17 = var8.getAttributes().iterator();

                              while(var17.hasNext()) {
                                 var24 = (Attribute)var17.next();
                                 if (!var16.hasAttr(var24.getKey())) {
                                    var16.attributes().put(var24);
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               var2.insert(var1.asComment());
            }

            return true;
         }
      };
      InBody = var6;
      HtmlTreeBuilderState var0 = new HtmlTreeBuilderState("Text", 7) {
         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (var1.isCharacter()) {
               var2.insert(var1.asCharacter());
            } else {
               if (var1.isEOF()) {
                  var2.error(this);
                  var2.pop();
                  var2.transition(var2.originalState());
                  return var2.process(var1);
               }

               if (var1.isEndTag()) {
                  var2.pop();
                  var2.transition(var2.originalState());
               }
            }

            return true;
         }
      };
      Text = var0;
      HtmlTreeBuilderState var1 = new HtmlTreeBuilderState("InTable", 8) {
         boolean anythingElse(Token var1, HtmlTreeBuilder var2) {
            var2.error(this);
            boolean var3;
            if (StringUtil.in(var2.currentElement().nodeName(), "table", "tbody", "tfoot", "thead", "tr")) {
               var2.setFosterInserts(true);
               var3 = var2.process(var1, InBody);
               var2.setFosterInserts(false);
            } else {
               var3 = var2.process(var1, InBody);
            }

            return var3;
         }

         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (var1.isCharacter()) {
               var2.newPendingTableCharacters();
               var2.markInsertionMode();
               var2.transition(InTableText);
               return var2.process(var1);
            } else if (var1.isComment()) {
               var2.insert(var1.asComment());
               return true;
            } else if (var1.isDoctype()) {
               var2.error(this);
               return false;
            } else if (var1.isStartTag()) {
               Token.StartTag var5 = var1.asStartTag();
               String var4 = var5.normalName();
               if (var4.equals("caption")) {
                  var2.clearStackToTableContext();
                  var2.insertMarkerToFormattingElements();
                  var2.insert(var5);
                  var2.transition(InCaption);
               } else if (var4.equals("colgroup")) {
                  var2.clearStackToTableContext();
                  var2.insert(var5);
                  var2.transition(InColumnGroup);
               } else {
                  if (var4.equals("col")) {
                     var2.processStartTag("colgroup");
                     return var2.process(var1);
                  }

                  if (StringUtil.in(var4, "tbody", "tfoot", "thead")) {
                     var2.clearStackToTableContext();
                     var2.insert(var5);
                     var2.transition(InTableBody);
                  } else {
                     if (StringUtil.in(var4, "td", "th", "tr")) {
                        var2.processStartTag("tbody");
                        return var2.process(var1);
                     }

                     if (var4.equals("table")) {
                        var2.error(this);
                        if (var2.processEndTag("table")) {
                           return var2.process(var1);
                        }
                     } else {
                        if (StringUtil.in(var4, "style", "script")) {
                           return var2.process(var1, InHead);
                        }

                        if (var4.equals("input")) {
                           if (!var5.attributes.get("type").equalsIgnoreCase("hidden")) {
                              return this.anythingElse(var1, var2);
                           }

                           var2.insertEmpty(var5);
                        } else {
                           if (!var4.equals("form")) {
                              return this.anythingElse(var1, var2);
                           }

                           var2.error(this);
                           if (var2.getFormElement() != null) {
                              return false;
                           }

                           var2.insertForm(var5, false);
                        }
                     }
                  }
               }

               return true;
            } else if (var1.isEndTag()) {
               String var3 = var1.asEndTag().normalName();
               if (var3.equals("table")) {
                  if (!var2.inTableScope(var3)) {
                     var2.error(this);
                     return false;
                  } else {
                     var2.popStackToClose("table");
                     var2.resetInsertionMode();
                     return true;
                  }
               } else if (StringUtil.in(var3, "body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr")) {
                  var2.error(this);
                  return false;
               } else {
                  return this.anythingElse(var1, var2);
               }
            } else if (var1.isEOF()) {
               if (var2.currentElement().nodeName().equals("html")) {
                  var2.error(this);
               }

               return true;
            } else {
               return this.anythingElse(var1, var2);
            }
         }
      };
      InTable = var1;
      HtmlTreeBuilderState var4 = new HtmlTreeBuilderState("InTableText", 9) {
         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (null.$SwitchMap$org$jsoup$parser$Token$TokenType[var1.type.ordinal()] == 5) {
               Token.Character var5 = var1.asCharacter();
               if (var5.getData().equals(HtmlTreeBuilderState.nullString)) {
                  var2.error(this);
                  return false;
               } else {
                  var2.getPendingTableCharacters().add(var5.getData());
                  return true;
               }
            } else {
               if (var2.getPendingTableCharacters().size() > 0) {
                  Iterator var3 = var2.getPendingTableCharacters().iterator();

                  while(var3.hasNext()) {
                     String var4 = (String)var3.next();
                     if (!HtmlTreeBuilderState.isWhitespace(var4)) {
                        var2.error(this);
                        if (StringUtil.in(var2.currentElement().nodeName(), "table", "tbody", "tfoot", "thead", "tr")) {
                           var2.setFosterInserts(true);
                           var2.process((new Token.Character()).data(var4), InBody);
                           var2.setFosterInserts(false);
                        } else {
                           var2.process((new Token.Character()).data(var4), InBody);
                        }
                     } else {
                        var2.insert((new Token.Character()).data(var4));
                     }
                  }

                  var2.newPendingTableCharacters();
               }

               var2.transition(var2.originalState());
               return var2.process(var1);
            }
         }
      };
      InTableText = var4;
      HtmlTreeBuilderState var8 = new HtmlTreeBuilderState("InCaption", 10) {
         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (var1.isEndTag() && var1.asEndTag().normalName().equals("caption")) {
               if (!var2.inTableScope(var1.asEndTag().normalName())) {
                  var2.error(this);
                  return false;
               }

               var2.generateImpliedEndTags();
               if (!var2.currentElement().nodeName().equals("caption")) {
                  var2.error(this);
               }

               var2.popStackToClose("caption");
               var2.clearFormattingElementsToLastMarker();
               var2.transition(InTable);
            } else {
               if ((!var1.isStartTag() || !StringUtil.in(var1.asStartTag().normalName(), "caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr")) && (!var1.isEndTag() || !var1.asEndTag().normalName().equals("table"))) {
                  if (var1.isEndTag() && StringUtil.in(var1.asEndTag().normalName(), "body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr")) {
                     var2.error(this);
                     return false;
                  } else {
                     return var2.process(var1, InBody);
                  }
               }

               var2.error(this);
               if (var2.processEndTag("caption")) {
                  return var2.process(var1);
               }
            }

            return true;
         }
      };
      InCaption = var8;
      HtmlTreeBuilderState var7 = new HtmlTreeBuilderState("InColumnGroup", 11) {
         private boolean anythingElse(Token var1, TreeBuilder var2) {
            return var2.processEndTag("colgroup") ? var2.process(var1) : true;
         }

         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (HtmlTreeBuilderState.isWhitespace(var1)) {
               var2.insert(var1.asCharacter());
               return true;
            } else {
               int var3 = null.$SwitchMap$org$jsoup$parser$Token$TokenType[var1.type.ordinal()];
               if (var3 != 1) {
                  if (var3 != 2) {
                     if (var3 != 3) {
                        if (var3 != 4) {
                           if (var3 != 6) {
                              return this.anythingElse(var1, var2);
                           }

                           if (var2.currentElement().nodeName().equals("html")) {
                              return true;
                           }

                           return this.anythingElse(var1, var2);
                        }

                        if (!var1.asEndTag().normalName.equals("colgroup")) {
                           return this.anythingElse(var1, var2);
                        }

                        if (var2.currentElement().nodeName().equals("html")) {
                           var2.error(this);
                           return false;
                        }

                        var2.pop();
                        var2.transition(InTable);
                     } else {
                        Token.StartTag var4 = var1.asStartTag();
                        String var5 = var4.normalName();
                        var5.hashCode();
                        if (!var5.equals("col")) {
                           if (!var5.equals("html")) {
                              return this.anythingElse(var1, var2);
                           }

                           return var2.process(var1, InBody);
                        }

                        var2.insertEmpty(var4);
                     }
                  } else {
                     var2.error(this);
                  }
               } else {
                  var2.insert(var1.asComment());
               }

               return true;
            }
         }
      };
      InColumnGroup = var7;
      HtmlTreeBuilderState var13 = new HtmlTreeBuilderState("InTableBody", 12) {
         private boolean anythingElse(Token var1, HtmlTreeBuilder var2) {
            return var2.process(var1, InTable);
         }

         private boolean exitTableBody(Token var1, HtmlTreeBuilder var2) {
            if (!var2.inTableScope("tbody") && !var2.inTableScope("thead") && !var2.inScope("tfoot")) {
               var2.error(this);
               return false;
            } else {
               var2.clearStackToTableBodyContext();
               var2.processEndTag(var2.currentElement().nodeName());
               return var2.process(var1);
            }
         }

         boolean process(Token var1, HtmlTreeBuilder var2) {
            int var3 = null.$SwitchMap$org$jsoup$parser$Token$TokenType[var1.type.ordinal()];
            if (var3 != 3) {
               if (var3 != 4) {
                  return this.anythingElse(var1, var2);
               }

               String var4 = var1.asEndTag().normalName();
               if (!StringUtil.in(var4, "tbody", "tfoot", "thead")) {
                  if (var4.equals("table")) {
                     return this.exitTableBody(var1, var2);
                  }

                  if (StringUtil.in(var4, "body", "caption", "col", "colgroup", "html", "td", "th", "tr")) {
                     var2.error(this);
                     return false;
                  }

                  return this.anythingElse(var1, var2);
               }

               if (!var2.inTableScope(var4)) {
                  var2.error(this);
                  return false;
               }

               var2.clearStackToTableBodyContext();
               var2.pop();
               var2.transition(InTable);
            } else {
               Token.StartTag var6 = var1.asStartTag();
               String var5 = var6.normalName();
               if (var5.equals("template")) {
                  var2.insert(var6);
               } else {
                  if (!var5.equals("tr")) {
                     if (StringUtil.in(var5, "th", "td")) {
                        var2.error(this);
                        var2.processStartTag("tr");
                        return var2.process(var6);
                     }

                     if (StringUtil.in(var5, "caption", "col", "colgroup", "tbody", "tfoot", "thead")) {
                        return this.exitTableBody(var1, var2);
                     }

                     return this.anythingElse(var1, var2);
                  }

                  var2.clearStackToTableBodyContext();
                  var2.insert(var6);
                  var2.transition(InRow);
               }
            }

            return true;
         }
      };
      InTableBody = var13;
      HtmlTreeBuilderState var9 = new HtmlTreeBuilderState("InRow", 13) {
         private boolean anythingElse(Token var1, HtmlTreeBuilder var2) {
            return var2.process(var1, InTable);
         }

         private boolean handleMissingTr(Token var1, TreeBuilder var2) {
            return var2.processEndTag("tr") ? var2.process(var1) : false;
         }

         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (var1.isStartTag()) {
               Token.StartTag var3 = var1.asStartTag();
               String var4 = var3.normalName();
               if (var4.equals("template")) {
                  var2.insert(var3);
               } else {
                  if (!StringUtil.in(var4, "th", "td")) {
                     if (StringUtil.in(var4, "caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr")) {
                        return this.handleMissingTr(var1, var2);
                     }

                     return this.anythingElse(var1, var2);
                  }

                  var2.clearStackToTableRowContext();
                  var2.insert(var3);
                  var2.transition(InCell);
                  var2.insertMarkerToFormattingElements();
               }
            } else {
               if (!var1.isEndTag()) {
                  return this.anythingElse(var1, var2);
               }

               String var5 = var1.asEndTag().normalName();
               if (!var5.equals("tr")) {
                  if (var5.equals("table")) {
                     return this.handleMissingTr(var1, var2);
                  }

                  if (StringUtil.in(var5, "tbody", "tfoot", "thead")) {
                     if (!var2.inTableScope(var5)) {
                        var2.error(this);
                        return false;
                     }

                     var2.processEndTag("tr");
                     return var2.process(var1);
                  }

                  if (StringUtil.in(var5, "body", "caption", "col", "colgroup", "html", "td", "th")) {
                     var2.error(this);
                     return false;
                  }

                  return this.anythingElse(var1, var2);
               }

               if (!var2.inTableScope(var5)) {
                  var2.error(this);
                  return false;
               }

               var2.clearStackToTableRowContext();
               var2.pop();
               var2.transition(InTableBody);
            }

            return true;
         }
      };
      InRow = var9;
      HtmlTreeBuilderState var22 = new HtmlTreeBuilderState("InCell", 14) {
         private boolean anythingElse(Token var1, HtmlTreeBuilder var2) {
            return var2.process(var1, InBody);
         }

         private void closeCell(HtmlTreeBuilder var1) {
            if (var1.inTableScope("td")) {
               var1.processEndTag("td");
            } else {
               var1.processEndTag("th");
            }

         }

         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (var1.isEndTag()) {
               String var3 = var1.asEndTag().normalName();
               if (StringUtil.in(var3, "td", "th")) {
                  if (!var2.inTableScope(var3)) {
                     var2.error(this);
                     var2.transition(InRow);
                     return false;
                  } else {
                     var2.generateImpliedEndTags();
                     if (!var2.currentElement().nodeName().equals(var3)) {
                        var2.error(this);
                     }

                     var2.popStackToClose(var3);
                     var2.clearFormattingElementsToLastMarker();
                     var2.transition(InRow);
                     return true;
                  }
               } else if (StringUtil.in(var3, "body", "caption", "col", "colgroup", "html")) {
                  var2.error(this);
                  return false;
               } else if (StringUtil.in(var3, "table", "tbody", "tfoot", "thead", "tr")) {
                  if (!var2.inTableScope(var3)) {
                     var2.error(this);
                     return false;
                  } else {
                     this.closeCell(var2);
                     return var2.process(var1);
                  }
               } else {
                  return this.anythingElse(var1, var2);
               }
            } else if (var1.isStartTag() && StringUtil.in(var1.asStartTag().normalName(), "caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr")) {
               if (!var2.inTableScope("td") && !var2.inTableScope("th")) {
                  var2.error(this);
                  return false;
               } else {
                  this.closeCell(var2);
                  return var2.process(var1);
               }
            } else {
               return this.anythingElse(var1, var2);
            }
         }
      };
      InCell = var22;
      HtmlTreeBuilderState var19 = new HtmlTreeBuilderState("InSelect", 15) {
         private boolean anythingElse(Token var1, HtmlTreeBuilder var2) {
            var2.error(this);
            return false;
         }

         boolean process(Token var1, HtmlTreeBuilder var2) {
            String var4;
            switch (null.$SwitchMap$org$jsoup$parser$Token$TokenType[var1.type.ordinal()]) {
               case 1:
                  var2.insert(var1.asComment());
                  break;
               case 2:
                  var2.error(this);
                  return false;
               case 3:
                  Token.StartTag var5 = var1.asStartTag();
                  var4 = var5.normalName();
                  if (var4.equals("html")) {
                     return var2.process(var5, InBody);
                  }

                  if (var4.equals("option")) {
                     if (var2.currentElement().nodeName().equals("option")) {
                        var2.processEndTag("option");
                     }

                     var2.insert(var5);
                  } else {
                     if (!var4.equals("optgroup")) {
                        if (var4.equals("select")) {
                           var2.error(this);
                           return var2.processEndTag("select");
                        }

                        if (StringUtil.in(var4, "input", "keygen", "textarea")) {
                           var2.error(this);
                           if (!var2.inSelectScope("select")) {
                              return false;
                           }

                           var2.processEndTag("select");
                           return var2.process(var5);
                        }

                        if (var4.equals("script")) {
                           return var2.process(var1, InHead);
                        }

                        return this.anythingElse(var1, var2);
                     }

                     if (var2.currentElement().nodeName().equals("option")) {
                        var2.processEndTag("option");
                     } else if (var2.currentElement().nodeName().equals("optgroup")) {
                        var2.processEndTag("optgroup");
                     }

                     var2.insert(var5);
                  }
                  break;
               case 4:
                  var4 = var1.asEndTag().normalName();
                  var4.hashCode();
                  switch (var4) {
                     case "option":
                        if (var2.currentElement().nodeName().equals("option")) {
                           var2.pop();
                        } else {
                           var2.error(this);
                        }

                        return true;
                     case "select":
                        if (!var2.inSelectScope(var4)) {
                           var2.error(this);
                           return false;
                        }

                        var2.popStackToClose(var4);
                        var2.resetInsertionMode();
                        return true;
                     case "optgroup":
                        if (var2.currentElement().nodeName().equals("option") && var2.aboveOnStack(var2.currentElement()) != null && var2.aboveOnStack(var2.currentElement()).nodeName().equals("optgroup")) {
                           var2.processEndTag("option");
                        }

                        if (var2.currentElement().nodeName().equals("optgroup")) {
                           var2.pop();
                        } else {
                           var2.error(this);
                        }

                        return true;
                     default:
                        return this.anythingElse(var1, var2);
                  }
               case 5:
                  Token.Character var6 = var1.asCharacter();
                  if (var6.getData().equals(HtmlTreeBuilderState.nullString)) {
                     var2.error(this);
                     return false;
                  }

                  var2.insert(var6);
                  break;
               case 6:
                  if (!var2.currentElement().nodeName().equals("html")) {
                     var2.error(this);
                  }
                  break;
               default:
                  return this.anythingElse(var1, var2);
            }

            return true;
         }
      };
      InSelect = var19;
      HtmlTreeBuilderState var21 = new HtmlTreeBuilderState("InSelectInTable", 16) {
         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (var1.isStartTag() && StringUtil.in(var1.asStartTag().normalName(), "caption", "table", "tbody", "tfoot", "thead", "tr", "td", "th")) {
               var2.error(this);
               var2.processEndTag("select");
               return var2.process(var1);
            } else if (var1.isEndTag() && StringUtil.in(var1.asEndTag().normalName(), "caption", "table", "tbody", "tfoot", "thead", "tr", "td", "th")) {
               var2.error(this);
               if (var2.inTableScope(var1.asEndTag().normalName())) {
                  var2.processEndTag("select");
                  return var2.process(var1);
               } else {
                  return false;
               }
            } else {
               return var2.process(var1, InSelect);
            }
         }
      };
      InSelectInTable = var21;
      HtmlTreeBuilderState var16 = new HtmlTreeBuilderState("AfterBody", 17) {
         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (HtmlTreeBuilderState.isWhitespace(var1)) {
               return var2.process(var1, InBody);
            } else {
               if (var1.isComment()) {
                  var2.insert(var1.asComment());
               } else {
                  if (var1.isDoctype()) {
                     var2.error(this);
                     return false;
                  }

                  if (var1.isStartTag() && var1.asStartTag().normalName().equals("html")) {
                     return var2.process(var1, InBody);
                  }

                  if (var1.isEndTag() && var1.asEndTag().normalName().equals("html")) {
                     if (var2.isFragmentParsing()) {
                        var2.error(this);
                        return false;
                     }

                     var2.transition(AfterAfterBody);
                  } else if (!var1.isEOF()) {
                     var2.error(this);
                     var2.transition(InBody);
                     return var2.process(var1);
                  }
               }

               return true;
            }
         }
      };
      AfterBody = var16;
      HtmlTreeBuilderState var15 = new HtmlTreeBuilderState("InFrameset", 18) {
         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (HtmlTreeBuilderState.isWhitespace(var1)) {
               var2.insert(var1.asCharacter());
            } else if (var1.isComment()) {
               var2.insert(var1.asComment());
            } else {
               if (var1.isDoctype()) {
                  var2.error(this);
                  return false;
               }

               if (var1.isStartTag()) {
                  Token.StartTag var5 = var1.asStartTag();
                  String var4 = var5.normalName();
                  var4.hashCode();
                  switch (var4) {
                     case "frameset":
                        var2.insert(var5);
                        break;
                     case "html":
                        return var2.process(var5, InBody);
                     case "frame":
                        var2.insertEmpty(var5);
                        break;
                     case "noframes":
                        return var2.process(var5, InHead);
                     default:
                        var2.error(this);
                        return false;
                  }
               } else if (var1.isEndTag() && var1.asEndTag().normalName().equals("frameset")) {
                  if (var2.currentElement().nodeName().equals("html")) {
                     var2.error(this);
                     return false;
                  }

                  var2.pop();
                  if (!var2.isFragmentParsing() && !var2.currentElement().nodeName().equals("frameset")) {
                     var2.transition(AfterFrameset);
                  }
               } else {
                  if (!var1.isEOF()) {
                     var2.error(this);
                     return false;
                  }

                  if (!var2.currentElement().nodeName().equals("html")) {
                     var2.error(this);
                  }
               }
            }

            return true;
         }
      };
      InFrameset = var15;
      HtmlTreeBuilderState var20 = new HtmlTreeBuilderState("AfterFrameset", 19) {
         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (HtmlTreeBuilderState.isWhitespace(var1)) {
               var2.insert(var1.asCharacter());
            } else if (var1.isComment()) {
               var2.insert(var1.asComment());
            } else {
               if (var1.isDoctype()) {
                  var2.error(this);
                  return false;
               }

               if (var1.isStartTag() && var1.asStartTag().normalName().equals("html")) {
                  return var2.process(var1, InBody);
               }

               if (var1.isEndTag() && var1.asEndTag().normalName().equals("html")) {
                  var2.transition(AfterAfterFrameset);
               } else {
                  if (var1.isStartTag() && var1.asStartTag().normalName().equals("noframes")) {
                     return var2.process(var1, InHead);
                  }

                  if (!var1.isEOF()) {
                     var2.error(this);
                     return false;
                  }
               }
            }

            return true;
         }
      };
      AfterFrameset = var20;
      HtmlTreeBuilderState var2 = new HtmlTreeBuilderState("AfterAfterBody", 20) {
         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (var1.isComment()) {
               var2.insert(var1.asComment());
            } else {
               if (var1.isDoctype() || HtmlTreeBuilderState.isWhitespace(var1) || var1.isStartTag() && var1.asStartTag().normalName().equals("html")) {
                  return var2.process(var1, InBody);
               }

               if (!var1.isEOF()) {
                  var2.error(this);
                  var2.transition(InBody);
                  return var2.process(var1);
               }
            }

            return true;
         }
      };
      AfterAfterBody = var2;
      HtmlTreeBuilderState var14 = new HtmlTreeBuilderState("AfterAfterFrameset", 21) {
         boolean process(Token var1, HtmlTreeBuilder var2) {
            if (var1.isComment()) {
               var2.insert(var1.asComment());
            } else {
               if (var1.isDoctype() || HtmlTreeBuilderState.isWhitespace(var1) || var1.isStartTag() && var1.asStartTag().normalName().equals("html")) {
                  return var2.process(var1, InBody);
               }

               if (!var1.isEOF()) {
                  if (var1.isStartTag() && var1.asStartTag().normalName().equals("noframes")) {
                     return var2.process(var1, InHead);
                  }

                  var2.error(this);
                  return false;
               }
            }

            return true;
         }
      };
      AfterAfterFrameset = var14;
      HtmlTreeBuilderState var5 = new HtmlTreeBuilderState("ForeignContent", 22) {
         boolean process(Token var1, HtmlTreeBuilder var2) {
            return true;
         }
      };
      ForeignContent = var5;
      $VALUES = new HtmlTreeBuilderState[]{var3, var17, var10, var18, var12, var11, var6, var0, var1, var4, var8, var7, var13, var9, var22, var19, var21, var16, var15, var20, var2, var14, var5};
      nullString = String.valueOf('\u0000');
   }

   private HtmlTreeBuilderState() {
   }

   // $FF: synthetic method
   HtmlTreeBuilderState(Object var3) {
      this();
   }

   private static void handleRawtext(Token.StartTag var0, HtmlTreeBuilder var1) {
      var1.tokeniser.transition(TokeniserState.Rawtext);
      var1.markInsertionMode();
      var1.transition(Text);
      var1.insert(var0);
   }

   private static void handleRcData(Token.StartTag var0, HtmlTreeBuilder var1) {
      var1.tokeniser.transition(TokeniserState.Rcdata);
      var1.markInsertionMode();
      var1.transition(Text);
      var1.insert(var0);
   }

   private static boolean isWhitespace(String var0) {
      return StringUtil.isBlank(var0);
   }

   private static boolean isWhitespace(Token var0) {
      return var0.isCharacter() ? isWhitespace(var0.asCharacter().getData()) : false;
   }

   abstract boolean process(Token var1, HtmlTreeBuilder var2);

   static final class Constants {
      static final String[] DdDt = new String[]{"dd", "dt"};
      static final String[] Formatters = new String[]{"b", "big", "code", "em", "font", "i", "s", "small", "strike", "strong", "tt", "u"};
      static final String[] Headings = new String[]{"h1", "h2", "h3", "h4", "h5", "h6"};
      static final String[] InBodyEndAdoptionFormatters = new String[]{"a", "b", "big", "code", "em", "font", "i", "nobr", "s", "small", "strike", "strong", "tt", "u"};
      static final String[] InBodyEndClosers = new String[]{"address", "article", "aside", "blockquote", "button", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", "summary", "ul"};
      static final String[] InBodyEndTableFosters = new String[]{"table", "tbody", "tfoot", "thead", "tr"};
      static final String[] InBodyStartApplets = new String[]{"applet", "marquee", "object"};
      static final String[] InBodyStartDrop = new String[]{"caption", "col", "colgroup", "frame", "head", "tbody", "td", "tfoot", "th", "thead", "tr"};
      static final String[] InBodyStartEmptyFormatters = new String[]{"area", "br", "embed", "img", "keygen", "wbr"};
      static final String[] InBodyStartInputAttribs = new String[]{"action", "name", "prompt"};
      static final String[] InBodyStartLiBreakers = new String[]{"address", "div", "p"};
      static final String[] InBodyStartMedia = new String[]{"param", "source", "track"};
      static final String[] InBodyStartOptions = new String[]{"optgroup", "option"};
      static final String[] InBodyStartPClosers = new String[]{"address", "article", "aside", "blockquote", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", "summary", "ul"};
      static final String[] InBodyStartPreListing = new String[]{"listing", "pre"};
      static final String[] InBodyStartRuby = new String[]{"rp", "rt"};
      static final String[] InBodyStartToHead = new String[]{"base", "basefont", "bgsound", "command", "link", "meta", "noframes", "script", "style", "title"};
   }
}
