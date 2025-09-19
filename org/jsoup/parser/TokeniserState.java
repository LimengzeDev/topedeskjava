package org.jsoup.parser;

enum TokeniserState {
   private static final TokeniserState[] $VALUES;
   AfterAttributeName,
   AfterAttributeValue_quoted,
   AfterDoctypeName,
   AfterDoctypePublicIdentifier,
   AfterDoctypePublicKeyword,
   AfterDoctypeSystemIdentifier,
   AfterDoctypeSystemKeyword,
   AttributeName,
   AttributeValue_doubleQuoted,
   AttributeValue_singleQuoted,
   AttributeValue_unquoted,
   BeforeAttributeName,
   BeforeAttributeValue,
   BeforeDoctypeName,
   BeforeDoctypePublicIdentifier,
   BeforeDoctypeSystemIdentifier,
   BetweenDoctypePublicAndSystemIdentifiers,
   BogusComment,
   BogusDoctype,
   CdataSection,
   CharacterReferenceInData,
   CharacterReferenceInRcdata,
   Comment,
   CommentEnd,
   CommentEndBang,
   CommentEndDash,
   CommentStart,
   CommentStartDash,
   Data,
   Doctype,
   DoctypeName,
   DoctypePublicIdentifier_doubleQuoted,
   DoctypePublicIdentifier_singleQuoted,
   DoctypeSystemIdentifier_doubleQuoted,
   DoctypeSystemIdentifier_singleQuoted,
   EndTagOpen,
   MarkupDeclarationOpen,
   PLAINTEXT,
   RCDATAEndTagName,
   RCDATAEndTagOpen,
   Rawtext,
   RawtextEndTagName,
   RawtextEndTagOpen,
   RawtextLessthanSign,
   Rcdata,
   RcdataLessthanSign,
   ScriptData,
   ScriptDataDoubleEscapeEnd,
   ScriptDataDoubleEscapeStart,
   ScriptDataDoubleEscaped,
   ScriptDataDoubleEscapedDash,
   ScriptDataDoubleEscapedDashDash,
   ScriptDataDoubleEscapedLessthanSign,
   ScriptDataEndTagName,
   ScriptDataEndTagOpen,
   ScriptDataEscapeStart,
   ScriptDataEscapeStartDash,
   ScriptDataEscaped,
   ScriptDataEscapedDash,
   ScriptDataEscapedDashDash,
   ScriptDataEscapedEndTagName,
   ScriptDataEscapedEndTagOpen,
   ScriptDataEscapedLessthanSign,
   ScriptDataLessthanSign,
   SelfClosingStartTag,
   TagName,
   TagOpen;

   static final char[] attributeDoubleValueCharsSorted;
   static final char[] attributeNameCharsSorted;
   static final char[] attributeSingleValueCharsSorted;
   static final char[] attributeValueUnquoted;
   private static final char eof = '\uffff';
   static final char nullChar = '\u0000';
   private static final char replacementChar = '�';
   private static final String replacementStr;

   static {
      TokeniserState var26 = new TokeniserState("Data", 0) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.current();
            if (var3 != 0) {
               if (var3 != '&') {
                  if (var3 != '<') {
                     if (var3 != '\uffff') {
                        var1.emit(var2.consumeData());
                     } else {
                        var1.emit((Token)(new Token.EOF()));
                     }
                  } else {
                     var1.advanceTransition(TagOpen);
                  }
               } else {
                  var1.advanceTransition(CharacterReferenceInData);
               }
            } else {
               var1.error((TokeniserState)this);
               var1.emit(var2.consume());
            }

         }
      };
      Data = var26;
      TokeniserState var48 = new TokeniserState("CharacterReferenceInData", 1) {
         void read(Tokeniser var1, CharacterReader var2) {
            TokeniserState.readCharRef(var1, Data);
         }
      };
      CharacterReferenceInData = var48;
      TokeniserState var34 = new TokeniserState("Rcdata", 2) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.current();
            if (var3 != 0) {
               if (var3 != '&') {
                  if (var3 != '<') {
                     if (var3 != '\uffff') {
                        var1.emit(var2.consumeToAny('&', '<', '\u0000'));
                     } else {
                        var1.emit((Token)(new Token.EOF()));
                     }
                  } else {
                     var1.advanceTransition(RcdataLessthanSign);
                  }
               } else {
                  var1.advanceTransition(CharacterReferenceInRcdata);
               }
            } else {
               var1.error((TokeniserState)this);
               var2.advance();
               var1.emit('�');
            }

         }
      };
      Rcdata = var34;
      TokeniserState var9 = new TokeniserState("CharacterReferenceInRcdata", 3) {
         void read(Tokeniser var1, CharacterReader var2) {
            TokeniserState.readCharRef(var1, Rcdata);
         }
      };
      CharacterReferenceInRcdata = var9;
      TokeniserState var52 = new TokeniserState("Rawtext", 4) {
         void read(Tokeniser var1, CharacterReader var2) {
            TokeniserState.readData(var1, var2, this, RawtextLessthanSign);
         }
      };
      Rawtext = var52;
      TokeniserState var46 = new TokeniserState("ScriptData", 5) {
         void read(Tokeniser var1, CharacterReader var2) {
            TokeniserState.readData(var1, var2, this, ScriptDataLessthanSign);
         }
      };
      ScriptData = var46;
      TokeniserState var2 = new TokeniserState("PLAINTEXT", 6) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.current();
            if (var3 != 0) {
               if (var3 != '\uffff') {
                  var1.emit(var2.consumeTo('\u0000'));
               } else {
                  var1.emit((Token)(new Token.EOF()));
               }
            } else {
               var1.error((TokeniserState)this);
               var2.advance();
               var1.emit('�');
            }

         }
      };
      PLAINTEXT = var2;
      TokeniserState var20 = new TokeniserState("TagOpen", 7) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.current();
            if (var3 != '!') {
               if (var3 != '/') {
                  if (var3 != '?') {
                     if (var2.matchesLetter()) {
                        var1.createTagPending(true);
                        var1.transition(TagName);
                     } else {
                        var1.error((TokeniserState)this);
                        var1.emit('<');
                        var1.transition(Data);
                     }
                  } else {
                     var1.advanceTransition(BogusComment);
                  }
               } else {
                  var1.advanceTransition(EndTagOpen);
               }
            } else {
               var1.advanceTransition(MarkupDeclarationOpen);
            }

         }
      };
      TagOpen = var20;
      TokeniserState var64 = new TokeniserState("EndTagOpen", 8) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.isEmpty()) {
               var1.eofError(this);
               var1.emit("</");
               var1.transition(Data);
            } else if (var2.matchesLetter()) {
               var1.createTagPending(false);
               var1.transition(TagName);
            } else if (var2.matches('>')) {
               var1.error((TokeniserState)this);
               var1.advanceTransition(Data);
            } else {
               var1.error((TokeniserState)this);
               var1.advanceTransition(BogusComment);
            }

         }
      };
      EndTagOpen = var64;
      TokeniserState var35 = new TokeniserState("TagName", 9) {
         void read(Tokeniser var1, CharacterReader var2) {
            String var4 = var2.consumeTagName();
            var1.tagPending.appendTagName(var4);
            char var3 = var2.consume();
            if (var3 != 0) {
               if (var3 != ' ') {
                  if (var3 == '/') {
                     var1.transition(SelfClosingStartTag);
                     return;
                  }

                  if (var3 == '>') {
                     var1.emitTagPending();
                     var1.transition(Data);
                     return;
                  }

                  if (var3 == '\uffff') {
                     var1.eofError(this);
                     var1.transition(Data);
                     return;
                  }

                  if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r') {
                     var1.tagPending.appendTagName(var3);
                     return;
                  }
               }

               var1.transition(BeforeAttributeName);
            } else {
               var1.tagPending.appendTagName(TokeniserState.replacementStr);
            }

         }
      };
      TagName = var35;
      TokeniserState var53 = new TokeniserState("RcdataLessthanSign", 10) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.matches('/')) {
               var1.createTempBuffer();
               var1.advanceTransition(RCDATAEndTagOpen);
            } else {
               if (var2.matchesLetter() && var1.appropriateEndTagName() != null) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("</");
                  var3.append(var1.appropriateEndTagName());
                  if (!var2.containsIgnoreCase(var3.toString())) {
                     var1.tagPending = var1.createTagPending(false).name(var1.appropriateEndTagName());
                     var1.emitTagPending();
                     var2.unconsume();
                     var1.transition(Data);
                     return;
                  }
               }

               var1.emit("<");
               var1.transition(Rcdata);
            }

         }
      };
      RcdataLessthanSign = var53;
      TokeniserState var51 = new TokeniserState("RCDATAEndTagOpen", 11) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.matchesLetter()) {
               var1.createTagPending(false);
               var1.tagPending.appendTagName(var2.current());
               var1.dataBuffer.append(var2.current());
               var1.advanceTransition(RCDATAEndTagName);
            } else {
               var1.emit("</");
               var1.transition(Rcdata);
            }

         }
      };
      RCDATAEndTagOpen = var51;
      TokeniserState var40 = new TokeniserState("RCDATAEndTagName", 12) {
         private void anythingElse(Tokeniser var1, CharacterReader var2) {
            StringBuilder var3 = new StringBuilder();
            var3.append("</");
            var3.append(var1.dataBuffer.toString());
            var1.emit(var3.toString());
            var2.unconsume();
            var1.transition(Rcdata);
         }

         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.matchesLetter()) {
               String var4 = var2.consumeLetterSequence();
               var1.tagPending.appendTagName(var4);
               var1.dataBuffer.append(var4);
            } else {
               char var3 = var2.consume();
               if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r' && var3 != ' ') {
                  if (var3 != '/') {
                     if (var3 != '>') {
                        this.anythingElse(var1, var2);
                     } else if (var1.isAppropriateEndTagToken()) {
                        var1.emitTagPending();
                        var1.transition(Data);
                     } else {
                        this.anythingElse(var1, var2);
                     }
                  } else if (var1.isAppropriateEndTagToken()) {
                     var1.transition(SelfClosingStartTag);
                  } else {
                     this.anythingElse(var1, var2);
                  }
               } else if (var1.isAppropriateEndTagToken()) {
                  var1.transition(BeforeAttributeName);
               } else {
                  this.anythingElse(var1, var2);
               }

            }
         }
      };
      RCDATAEndTagName = var40;
      TokeniserState var39 = new TokeniserState("RawtextLessthanSign", 13) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.matches('/')) {
               var1.createTempBuffer();
               var1.advanceTransition(RawtextEndTagOpen);
            } else {
               var1.emit('<');
               var1.transition(Rawtext);
            }

         }
      };
      RawtextLessthanSign = var39;
      TokeniserState var56 = new TokeniserState("RawtextEndTagOpen", 14) {
         void read(Tokeniser var1, CharacterReader var2) {
            TokeniserState.readEndTag(var1, var2, RawtextEndTagName, Rawtext);
         }
      };
      RawtextEndTagOpen = var56;
      TokeniserState var17 = new TokeniserState("RawtextEndTagName", 15) {
         void read(Tokeniser var1, CharacterReader var2) {
            TokeniserState.handleDataEndTag(var1, var2, Rawtext);
         }
      };
      RawtextEndTagName = var17;
      TokeniserState var33 = new TokeniserState("ScriptDataLessthanSign", 16) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != '!') {
               if (var3 != '/') {
                  var1.emit("<");
                  var2.unconsume();
                  var1.transition(ScriptData);
               } else {
                  var1.createTempBuffer();
                  var1.transition(ScriptDataEndTagOpen);
               }
            } else {
               var1.emit("<!");
               var1.transition(ScriptDataEscapeStart);
            }

         }
      };
      ScriptDataLessthanSign = var33;
      TokeniserState var63 = new TokeniserState("ScriptDataEndTagOpen", 17) {
         void read(Tokeniser var1, CharacterReader var2) {
            TokeniserState.readEndTag(var1, var2, ScriptDataEndTagName, ScriptData);
         }
      };
      ScriptDataEndTagOpen = var63;
      TokeniserState var61 = new TokeniserState("ScriptDataEndTagName", 18) {
         void read(Tokeniser var1, CharacterReader var2) {
            TokeniserState.handleDataEndTag(var1, var2, ScriptData);
         }
      };
      ScriptDataEndTagName = var61;
      TokeniserState var60 = new TokeniserState("ScriptDataEscapeStart", 19) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.matches('-')) {
               var1.emit('-');
               var1.advanceTransition(ScriptDataEscapeStartDash);
            } else {
               var1.transition(ScriptData);
            }

         }
      };
      ScriptDataEscapeStart = var60;
      TokeniserState var15 = new TokeniserState("ScriptDataEscapeStartDash", 20) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.matches('-')) {
               var1.emit('-');
               var1.advanceTransition(ScriptDataEscapedDashDash);
            } else {
               var1.transition(ScriptData);
            }

         }
      };
      ScriptDataEscapeStartDash = var15;
      TokeniserState var21 = new TokeniserState("ScriptDataEscaped", 21) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.isEmpty()) {
               var1.eofError(this);
               var1.transition(Data);
            } else {
               char var3 = var2.current();
               if (var3 != 0) {
                  if (var3 != '-') {
                     if (var3 != '<') {
                        var1.emit(var2.consumeToAny('-', '<', '\u0000'));
                     } else {
                        var1.advanceTransition(ScriptDataEscapedLessthanSign);
                     }
                  } else {
                     var1.emit('-');
                     var1.advanceTransition(ScriptDataEscapedDash);
                  }
               } else {
                  var1.error((TokeniserState)this);
                  var2.advance();
                  var1.emit('�');
               }

            }
         }
      };
      ScriptDataEscaped = var21;
      TokeniserState var29 = new TokeniserState("ScriptDataEscapedDash", 22) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.isEmpty()) {
               var1.eofError(this);
               var1.transition(Data);
            } else {
               char var3 = var2.consume();
               if (var3 != 0) {
                  if (var3 != '-') {
                     if (var3 != '<') {
                        var1.emit(var3);
                        var1.transition(ScriptDataEscaped);
                     } else {
                        var1.transition(ScriptDataEscapedLessthanSign);
                     }
                  } else {
                     var1.emit(var3);
                     var1.transition(ScriptDataEscapedDashDash);
                  }
               } else {
                  var1.error((TokeniserState)this);
                  var1.emit('�');
                  var1.transition(ScriptDataEscaped);
               }

            }
         }
      };
      ScriptDataEscapedDash = var29;
      TokeniserState var54 = new TokeniserState("ScriptDataEscapedDashDash", 23) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.isEmpty()) {
               var1.eofError(this);
               var1.transition(Data);
            } else {
               char var3 = var2.consume();
               if (var3 != 0) {
                  if (var3 != '-') {
                     if (var3 != '<') {
                        if (var3 != '>') {
                           var1.emit(var3);
                           var1.transition(ScriptDataEscaped);
                        } else {
                           var1.emit(var3);
                           var1.transition(ScriptData);
                        }
                     } else {
                        var1.transition(ScriptDataEscapedLessthanSign);
                     }
                  } else {
                     var1.emit(var3);
                  }
               } else {
                  var1.error((TokeniserState)this);
                  var1.emit('�');
                  var1.transition(ScriptDataEscaped);
               }

            }
         }
      };
      ScriptDataEscapedDashDash = var54;
      TokeniserState var36 = new TokeniserState("ScriptDataEscapedLessthanSign", 24) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.matchesLetter()) {
               var1.createTempBuffer();
               var1.dataBuffer.append(var2.current());
               StringBuilder var3 = new StringBuilder();
               var3.append("<");
               var3.append(var2.current());
               var1.emit(var3.toString());
               var1.advanceTransition(ScriptDataDoubleEscapeStart);
            } else if (var2.matches('/')) {
               var1.createTempBuffer();
               var1.advanceTransition(ScriptDataEscapedEndTagOpen);
            } else {
               var1.emit('<');
               var1.transition(ScriptDataEscaped);
            }

         }
      };
      ScriptDataEscapedLessthanSign = var36;
      TokeniserState var10 = new TokeniserState("ScriptDataEscapedEndTagOpen", 25) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.matchesLetter()) {
               var1.createTagPending(false);
               var1.tagPending.appendTagName(var2.current());
               var1.dataBuffer.append(var2.current());
               var1.advanceTransition(ScriptDataEscapedEndTagName);
            } else {
               var1.emit("</");
               var1.transition(ScriptDataEscaped);
            }

         }
      };
      ScriptDataEscapedEndTagOpen = var10;
      TokeniserState var13 = new TokeniserState("ScriptDataEscapedEndTagName", 26) {
         void read(Tokeniser var1, CharacterReader var2) {
            TokeniserState.handleDataEndTag(var1, var2, ScriptDataEscaped);
         }
      };
      ScriptDataEscapedEndTagName = var13;
      TokeniserState var59 = new TokeniserState("ScriptDataDoubleEscapeStart", 27) {
         void read(Tokeniser var1, CharacterReader var2) {
            TokeniserState.handleDataDoubleEscapeTag(var1, var2, ScriptDataDoubleEscaped, ScriptDataEscaped);
         }
      };
      ScriptDataDoubleEscapeStart = var59;
      TokeniserState var22 = new TokeniserState("ScriptDataDoubleEscaped", 28) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.current();
            if (var3 != 0) {
               if (var3 != '-') {
                  if (var3 != '<') {
                     if (var3 != '\uffff') {
                        var1.emit(var2.consumeToAny('-', '<', '\u0000'));
                     } else {
                        var1.eofError(this);
                        var1.transition(Data);
                     }
                  } else {
                     var1.emit(var3);
                     var1.advanceTransition(ScriptDataDoubleEscapedLessthanSign);
                  }
               } else {
                  var1.emit(var3);
                  var1.advanceTransition(ScriptDataDoubleEscapedDash);
               }
            } else {
               var1.error((TokeniserState)this);
               var2.advance();
               var1.emit('�');
            }

         }
      };
      ScriptDataDoubleEscaped = var22;
      TokeniserState var57 = new TokeniserState("ScriptDataDoubleEscapedDash", 29) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != 0) {
               if (var3 != '-') {
                  if (var3 != '<') {
                     if (var3 != '\uffff') {
                        var1.emit(var3);
                        var1.transition(ScriptDataDoubleEscaped);
                     } else {
                        var1.eofError(this);
                        var1.transition(Data);
                     }
                  } else {
                     var1.emit(var3);
                     var1.transition(ScriptDataDoubleEscapedLessthanSign);
                  }
               } else {
                  var1.emit(var3);
                  var1.transition(ScriptDataDoubleEscapedDashDash);
               }
            } else {
               var1.error((TokeniserState)this);
               var1.emit('�');
               var1.transition(ScriptDataDoubleEscaped);
            }

         }
      };
      ScriptDataDoubleEscapedDash = var57;
      TokeniserState var24 = new TokeniserState("ScriptDataDoubleEscapedDashDash", 30) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != 0) {
               if (var3 != '-') {
                  if (var3 != '<') {
                     if (var3 != '>') {
                        if (var3 != '\uffff') {
                           var1.emit(var3);
                           var1.transition(ScriptDataDoubleEscaped);
                        } else {
                           var1.eofError(this);
                           var1.transition(Data);
                        }
                     } else {
                        var1.emit(var3);
                        var1.transition(ScriptData);
                     }
                  } else {
                     var1.emit(var3);
                     var1.transition(ScriptDataDoubleEscapedLessthanSign);
                  }
               } else {
                  var1.emit(var3);
               }
            } else {
               var1.error((TokeniserState)this);
               var1.emit('�');
               var1.transition(ScriptDataDoubleEscaped);
            }

         }
      };
      ScriptDataDoubleEscapedDashDash = var24;
      TokeniserState var47 = new TokeniserState("ScriptDataDoubleEscapedLessthanSign", 31) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.matches('/')) {
               var1.emit('/');
               var1.createTempBuffer();
               var1.advanceTransition(ScriptDataDoubleEscapeEnd);
            } else {
               var1.transition(ScriptDataDoubleEscaped);
            }

         }
      };
      ScriptDataDoubleEscapedLessthanSign = var47;
      TokeniserState var27 = new TokeniserState("ScriptDataDoubleEscapeEnd", 32) {
         void read(Tokeniser var1, CharacterReader var2) {
            TokeniserState.handleDataDoubleEscapeTag(var1, var2, ScriptDataEscaped, ScriptDataDoubleEscaped);
         }
      };
      ScriptDataDoubleEscapeEnd = var27;
      TokeniserState var50 = new TokeniserState("BeforeAttributeName", 33) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != 0) {
               if (var3 != ' ') {
                  if (var3 != '"' && var3 != '\'') {
                     if (var3 == '/') {
                        var1.transition(SelfClosingStartTag);
                        return;
                     }

                     if (var3 == '\uffff') {
                        var1.eofError(this);
                        var1.transition(Data);
                        return;
                     }

                     if (var3 == '\t' || var3 == '\n' || var3 == '\f' || var3 == '\r') {
                        return;
                     }

                     switch (var3) {
                        case '<':
                        case '=':
                           break;
                        case '>':
                           var1.emitTagPending();
                           var1.transition(Data);
                           return;
                        default:
                           var1.tagPending.newAttribute();
                           var2.unconsume();
                           var1.transition(AttributeName);
                           return;
                     }
                  }

                  var1.error((TokeniserState)this);
                  var1.tagPending.newAttribute();
                  var1.tagPending.appendAttributeName(var3);
                  var1.transition(AttributeName);
               }
            } else {
               var1.error((TokeniserState)this);
               var1.tagPending.newAttribute();
               var2.unconsume();
               var1.transition(AttributeName);
            }

         }
      };
      BeforeAttributeName = var50;
      TokeniserState var43 = new TokeniserState("AttributeName", 34) {
         void read(Tokeniser var1, CharacterReader var2) {
            String var4 = var2.consumeToAnySorted(attributeNameCharsSorted);
            var1.tagPending.appendAttributeName(var4);
            char var3 = var2.consume();
            if (var3 != 0) {
               label69: {
                  if (var3 != ' ') {
                     if (var3 == '"' || var3 == '\'') {
                        break label69;
                     }

                     if (var3 == '/') {
                        var1.transition(SelfClosingStartTag);
                        return;
                     }

                     if (var3 == '\uffff') {
                        var1.eofError(this);
                        var1.transition(Data);
                        return;
                     }

                     if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r') {
                        switch (var3) {
                           case '<':
                              break label69;
                           case '=':
                              var1.transition(BeforeAttributeValue);
                              return;
                           case '>':
                              var1.emitTagPending();
                              var1.transition(Data);
                              return;
                           default:
                              var1.tagPending.appendAttributeName(var3);
                              return;
                        }
                     }
                  }

                  var1.transition(AfterAttributeName);
                  return;
               }

               var1.error((TokeniserState)this);
               var1.tagPending.appendAttributeName(var3);
            } else {
               var1.error((TokeniserState)this);
               var1.tagPending.appendAttributeName('�');
            }

         }
      };
      AttributeName = var43;
      TokeniserState var11 = new TokeniserState("AfterAttributeName", 35) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != 0) {
               if (var3 != ' ') {
                  if (var3 != '"' && var3 != '\'') {
                     if (var3 == '/') {
                        var1.transition(SelfClosingStartTag);
                        return;
                     }

                     if (var3 == '\uffff') {
                        var1.eofError(this);
                        var1.transition(Data);
                        return;
                     }

                     if (var3 == '\t' || var3 == '\n' || var3 == '\f' || var3 == '\r') {
                        return;
                     }

                     switch (var3) {
                        case '<':
                           break;
                        case '=':
                           var1.transition(BeforeAttributeValue);
                           return;
                        case '>':
                           var1.emitTagPending();
                           var1.transition(Data);
                           return;
                        default:
                           var1.tagPending.newAttribute();
                           var2.unconsume();
                           var1.transition(AttributeName);
                           return;
                     }
                  }

                  var1.error((TokeniserState)this);
                  var1.tagPending.newAttribute();
                  var1.tagPending.appendAttributeName(var3);
                  var1.transition(AttributeName);
               }
            } else {
               var1.error((TokeniserState)this);
               var1.tagPending.appendAttributeName('�');
               var1.transition(AttributeName);
            }

         }
      };
      AfterAttributeName = var11;
      TokeniserState var37 = new TokeniserState("BeforeAttributeValue", 36) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != 0) {
               if (var3 != ' ') {
                  if (var3 != '"') {
                     if (var3 != '`') {
                        if (var3 == '\uffff') {
                           var1.eofError(this);
                           var1.emitTagPending();
                           var1.transition(Data);
                           return;
                        }

                        if (var3 == '\t' || var3 == '\n' || var3 == '\f' || var3 == '\r') {
                           return;
                        }

                        if (var3 == '&') {
                           var2.unconsume();
                           var1.transition(AttributeValue_unquoted);
                           return;
                        }

                        if (var3 == '\'') {
                           var1.transition(AttributeValue_singleQuoted);
                           return;
                        }

                        switch (var3) {
                           case '<':
                           case '=':
                              break;
                           case '>':
                              var1.error((TokeniserState)this);
                              var1.emitTagPending();
                              var1.transition(Data);
                              return;
                           default:
                              var2.unconsume();
                              var1.transition(AttributeValue_unquoted);
                              return;
                        }
                     }

                     var1.error((TokeniserState)this);
                     var1.tagPending.appendAttributeValue(var3);
                     var1.transition(AttributeValue_unquoted);
                  } else {
                     var1.transition(AttributeValue_doubleQuoted);
                  }
               }
            } else {
               var1.error((TokeniserState)this);
               var1.tagPending.appendAttributeValue('�');
               var1.transition(AttributeValue_unquoted);
            }

         }
      };
      BeforeAttributeValue = var37;
      TokeniserState var38 = new TokeniserState("AttributeValue_doubleQuoted", 37) {
         void read(Tokeniser var1, CharacterReader var2) {
            String var4 = var2.consumeToAny(attributeDoubleValueCharsSorted);
            if (var4.length() > 0) {
               var1.tagPending.appendAttributeValue(var4);
            } else {
               var1.tagPending.setEmptyAttributeValue();
            }

            char var3 = var2.consume();
            if (var3 != 0) {
               if (var3 != '"') {
                  if (var3 != '&') {
                     if (var3 != '\uffff') {
                        var1.tagPending.appendAttributeValue(var3);
                     } else {
                        var1.eofError(this);
                        var1.transition(Data);
                     }
                  } else {
                     int[] var5 = var1.consumeCharacterReference('"', true);
                     if (var5 != null) {
                        var1.tagPending.appendAttributeValue(var5);
                     } else {
                        var1.tagPending.appendAttributeValue('&');
                     }
                  }
               } else {
                  var1.transition(AfterAttributeValue_quoted);
               }
            } else {
               var1.error((TokeniserState)this);
               var1.tagPending.appendAttributeValue('�');
            }

         }
      };
      AttributeValue_doubleQuoted = var38;
      TokeniserState var4 = new TokeniserState("AttributeValue_singleQuoted", 38) {
         void read(Tokeniser var1, CharacterReader var2) {
            String var4 = var2.consumeToAny(attributeSingleValueCharsSorted);
            if (var4.length() > 0) {
               var1.tagPending.appendAttributeValue(var4);
            } else {
               var1.tagPending.setEmptyAttributeValue();
            }

            char var3 = var2.consume();
            if (var3 != 0) {
               if (var3 != '\uffff') {
                  if (var3 != '&') {
                     if (var3 != '\'') {
                        var1.tagPending.appendAttributeValue(var3);
                     } else {
                        var1.transition(AfterAttributeValue_quoted);
                     }
                  } else {
                     int[] var5 = var1.consumeCharacterReference('\'', true);
                     if (var5 != null) {
                        var1.tagPending.appendAttributeValue(var5);
                     } else {
                        var1.tagPending.appendAttributeValue('&');
                     }
                  }
               } else {
                  var1.eofError(this);
                  var1.transition(Data);
               }
            } else {
               var1.error((TokeniserState)this);
               var1.tagPending.appendAttributeValue('�');
            }

         }
      };
      AttributeValue_singleQuoted = var4;
      TokeniserState var7 = new TokeniserState("AttributeValue_unquoted", 39) {
         void read(Tokeniser var1, CharacterReader var2) {
            String var4 = var2.consumeToAnySorted(attributeValueUnquoted);
            if (var4.length() > 0) {
               var1.tagPending.appendAttributeValue(var4);
            }

            char var3 = var2.consume();
            if (var3 != 0) {
               label71: {
                  if (var3 != ' ') {
                     if (var3 == '"' || var3 == '`') {
                        break label71;
                     }

                     if (var3 == '\uffff') {
                        var1.eofError(this);
                        var1.transition(Data);
                        return;
                     }

                     if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r') {
                        if (var3 == '&') {
                           int[] var5 = var1.consumeCharacterReference('>', true);
                           if (var5 != null) {
                              var1.tagPending.appendAttributeValue(var5);
                           } else {
                              var1.tagPending.appendAttributeValue('&');
                           }

                           return;
                        }

                        if (var3 != '\'') {
                           switch (var3) {
                              case '<':
                              case '=':
                                 break label71;
                              case '>':
                                 var1.emitTagPending();
                                 var1.transition(Data);
                                 return;
                              default:
                                 var1.tagPending.appendAttributeValue(var3);
                                 return;
                           }
                        }
                        break label71;
                     }
                  }

                  var1.transition(BeforeAttributeName);
                  return;
               }

               var1.error((TokeniserState)this);
               var1.tagPending.appendAttributeValue(var3);
            } else {
               var1.error((TokeniserState)this);
               var1.tagPending.appendAttributeValue('�');
            }

         }
      };
      AttributeValue_unquoted = var7;
      TokeniserState var3 = new TokeniserState("AfterAttributeValue_quoted", 40) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r' && var3 != ' ') {
               if (var3 != '/') {
                  if (var3 != '>') {
                     if (var3 != '\uffff') {
                        var1.error((TokeniserState)this);
                        var2.unconsume();
                        var1.transition(BeforeAttributeName);
                     } else {
                        var1.eofError(this);
                        var1.transition(Data);
                     }
                  } else {
                     var1.emitTagPending();
                     var1.transition(Data);
                  }
               } else {
                  var1.transition(SelfClosingStartTag);
               }
            } else {
               var1.transition(BeforeAttributeName);
            }

         }
      };
      AfterAttributeValue_quoted = var3;
      TokeniserState var32 = new TokeniserState("SelfClosingStartTag", 41) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != '>') {
               if (var3 != '\uffff') {
                  var1.error((TokeniserState)this);
                  var2.unconsume();
                  var1.transition(BeforeAttributeName);
               } else {
                  var1.eofError(this);
                  var1.transition(Data);
               }
            } else {
               var1.tagPending.selfClosing = true;
               var1.emitTagPending();
               var1.transition(Data);
            }

         }
      };
      SelfClosingStartTag = var32;
      TokeniserState var58 = new TokeniserState("BogusComment", 42) {
         void read(Tokeniser var1, CharacterReader var2) {
            var2.unconsume();
            Token.Comment var3 = new Token.Comment();
            var3.bogus = true;
            var3.data.append(var2.consumeTo('>'));
            var1.emit((Token)var3);
            var1.advanceTransition(Data);
         }
      };
      BogusComment = var58;
      TokeniserState var8 = new TokeniserState("MarkupDeclarationOpen", 43) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.matchConsume("--")) {
               var1.createCommentPending();
               var1.transition(CommentStart);
            } else if (var2.matchConsumeIgnoreCase("DOCTYPE")) {
               var1.transition(Doctype);
            } else if (var2.matchConsume("[CDATA[")) {
               var1.createTempBuffer();
               var1.transition(CdataSection);
            } else {
               var1.error((TokeniserState)this);
               var1.advanceTransition(BogusComment);
            }

         }
      };
      MarkupDeclarationOpen = var8;
      TokeniserState var16 = new TokeniserState("CommentStart", 44) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != 0) {
               if (var3 != '-') {
                  if (var3 != '>') {
                     if (var3 != '\uffff') {
                        var1.commentPending.data.append(var3);
                        var1.transition(Comment);
                     } else {
                        var1.eofError(this);
                        var1.emitCommentPending();
                        var1.transition(Data);
                     }
                  } else {
                     var1.error((TokeniserState)this);
                     var1.emitCommentPending();
                     var1.transition(Data);
                  }
               } else {
                  var1.transition(CommentStartDash);
               }
            } else {
               var1.error((TokeniserState)this);
               var1.commentPending.data.append('�');
               var1.transition(Comment);
            }

         }
      };
      CommentStart = var16;
      TokeniserState var5 = new TokeniserState("CommentStartDash", 45) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != 0) {
               if (var3 != '-') {
                  if (var3 != '>') {
                     if (var3 != '\uffff') {
                        var1.commentPending.data.append(var3);
                        var1.transition(Comment);
                     } else {
                        var1.eofError(this);
                        var1.emitCommentPending();
                        var1.transition(Data);
                     }
                  } else {
                     var1.error((TokeniserState)this);
                     var1.emitCommentPending();
                     var1.transition(Data);
                  }
               } else {
                  var1.transition(CommentStartDash);
               }
            } else {
               var1.error((TokeniserState)this);
               var1.commentPending.data.append('�');
               var1.transition(Comment);
            }

         }
      };
      CommentStartDash = var5;
      TokeniserState var6 = new TokeniserState("Comment", 46) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.current();
            if (var3 != 0) {
               if (var3 != '-') {
                  if (var3 != '\uffff') {
                     var1.commentPending.data.append(var2.consumeToAny('-', '\u0000'));
                  } else {
                     var1.eofError(this);
                     var1.emitCommentPending();
                     var1.transition(Data);
                  }
               } else {
                  var1.advanceTransition(CommentEndDash);
               }
            } else {
               var1.error((TokeniserState)this);
               var2.advance();
               var1.commentPending.data.append('�');
            }

         }
      };
      Comment = var6;
      TokeniserState var28 = new TokeniserState("CommentEndDash", 47) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            StringBuilder var4;
            if (var3 != 0) {
               if (var3 != '-') {
                  if (var3 != '\uffff') {
                     var4 = var1.commentPending.data;
                     var4.append('-');
                     var4.append(var3);
                     var1.transition(Comment);
                  } else {
                     var1.eofError(this);
                     var1.emitCommentPending();
                     var1.transition(Data);
                  }
               } else {
                  var1.transition(CommentEnd);
               }
            } else {
               var1.error((TokeniserState)this);
               var4 = var1.commentPending.data;
               var4.append('-');
               var4.append('�');
               var1.transition(Comment);
            }

         }
      };
      CommentEndDash = var28;
      TokeniserState var31 = new TokeniserState("CommentEnd", 48) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            StringBuilder var4;
            if (var3 != 0) {
               if (var3 != '!') {
                  if (var3 != '-') {
                     if (var3 != '>') {
                        if (var3 != '\uffff') {
                           var1.error((TokeniserState)this);
                           var4 = var1.commentPending.data;
                           var4.append("--");
                           var4.append(var3);
                           var1.transition(Comment);
                        } else {
                           var1.eofError(this);
                           var1.emitCommentPending();
                           var1.transition(Data);
                        }
                     } else {
                        var1.emitCommentPending();
                        var1.transition(Data);
                     }
                  } else {
                     var1.error((TokeniserState)this);
                     var1.commentPending.data.append('-');
                  }
               } else {
                  var1.error((TokeniserState)this);
                  var1.transition(CommentEndBang);
               }
            } else {
               var1.error((TokeniserState)this);
               var4 = var1.commentPending.data;
               var4.append("--");
               var4.append('�');
               var1.transition(Comment);
            }

         }
      };
      CommentEnd = var31;
      TokeniserState var25 = new TokeniserState("CommentEndBang", 49) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            StringBuilder var4;
            if (var3 != 0) {
               if (var3 != '-') {
                  if (var3 != '>') {
                     if (var3 != '\uffff') {
                        var4 = var1.commentPending.data;
                        var4.append("--!");
                        var4.append(var3);
                        var1.transition(Comment);
                     } else {
                        var1.eofError(this);
                        var1.emitCommentPending();
                        var1.transition(Data);
                     }
                  } else {
                     var1.emitCommentPending();
                     var1.transition(Data);
                  }
               } else {
                  var1.commentPending.data.append("--!");
                  var1.transition(CommentEndDash);
               }
            } else {
               var1.error((TokeniserState)this);
               var4 = var1.commentPending.data;
               var4.append("--!");
               var4.append('�');
               var1.transition(Comment);
            }

         }
      };
      CommentEndBang = var25;
      TokeniserState var49 = new TokeniserState("Doctype", 50) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r' && var3 != ' ') {
               if (var3 != '>') {
                  if (var3 != '\uffff') {
                     var1.error((TokeniserState)this);
                     var1.transition(BeforeDoctypeName);
                     return;
                  }

                  var1.eofError(this);
               }

               var1.error((TokeniserState)this);
               var1.createDoctypePending();
               var1.doctypePending.forceQuirks = true;
               var1.emitDoctypePending();
               var1.transition(Data);
            } else {
               var1.transition(BeforeDoctypeName);
            }

         }
      };
      Doctype = var49;
      TokeniserState var62 = new TokeniserState("BeforeDoctypeName", 51) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.matchesLetter()) {
               var1.createDoctypePending();
               var1.transition(DoctypeName);
            } else {
               char var3 = var2.consume();
               if (var3 != 0) {
                  if (var3 != ' ') {
                     if (var3 != '\uffff') {
                        if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r') {
                           var1.createDoctypePending();
                           var1.doctypePending.name.append(var3);
                           var1.transition(DoctypeName);
                        }
                     } else {
                        var1.eofError(this);
                        var1.createDoctypePending();
                        var1.doctypePending.forceQuirks = true;
                        var1.emitDoctypePending();
                        var1.transition(Data);
                     }
                  }
               } else {
                  var1.error((TokeniserState)this);
                  var1.createDoctypePending();
                  var1.doctypePending.name.append('�');
                  var1.transition(DoctypeName);
               }

            }
         }
      };
      BeforeDoctypeName = var62;
      TokeniserState var14 = new TokeniserState("DoctypeName", 52) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.matchesLetter()) {
               String var4 = var2.consumeLetterSequence();
               var1.doctypePending.name.append(var4);
            } else {
               char var3 = var2.consume();
               if (var3 != 0) {
                  if (var3 != ' ') {
                     if (var3 == '>') {
                        var1.emitDoctypePending();
                        var1.transition(Data);
                        return;
                     }

                     if (var3 == '\uffff') {
                        var1.eofError(this);
                        var1.doctypePending.forceQuirks = true;
                        var1.emitDoctypePending();
                        var1.transition(Data);
                        return;
                     }

                     if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r') {
                        var1.doctypePending.name.append(var3);
                        return;
                     }
                  }

                  var1.transition(AfterDoctypeName);
               } else {
                  var1.error((TokeniserState)this);
                  var1.doctypePending.name.append('�');
               }

            }
         }
      };
      DoctypeName = var14;
      TokeniserState var23 = new TokeniserState("AfterDoctypeName", 53) {
         void read(Tokeniser var1, CharacterReader var2) {
            if (var2.isEmpty()) {
               var1.eofError(this);
               var1.doctypePending.forceQuirks = true;
               var1.emitDoctypePending();
               var1.transition(Data);
            } else {
               if (var2.matchesAny('\t', '\n', '\r', '\f', ' ')) {
                  var2.advance();
               } else if (var2.matches('>')) {
                  var1.emitDoctypePending();
                  var1.advanceTransition(Data);
               } else if (var2.matchConsumeIgnoreCase("PUBLIC")) {
                  var1.doctypePending.pubSysKey = "PUBLIC";
                  var1.transition(AfterDoctypePublicKeyword);
               } else if (var2.matchConsumeIgnoreCase("SYSTEM")) {
                  var1.doctypePending.pubSysKey = "SYSTEM";
                  var1.transition(AfterDoctypeSystemKeyword);
               } else {
                  var1.error((TokeniserState)this);
                  var1.doctypePending.forceQuirks = true;
                  var1.advanceTransition(BogusDoctype);
               }

            }
         }
      };
      AfterDoctypeName = var23;
      TokeniserState var42 = new TokeniserState("AfterDoctypePublicKeyword", 54) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r' && var3 != ' ') {
               if (var3 != '"') {
                  if (var3 != '\'') {
                     if (var3 != '>') {
                        if (var3 != '\uffff') {
                           var1.error((TokeniserState)this);
                           var1.doctypePending.forceQuirks = true;
                           var1.transition(BogusDoctype);
                        } else {
                           var1.eofError(this);
                           var1.doctypePending.forceQuirks = true;
                           var1.emitDoctypePending();
                           var1.transition(Data);
                        }
                     } else {
                        var1.error((TokeniserState)this);
                        var1.doctypePending.forceQuirks = true;
                        var1.emitDoctypePending();
                        var1.transition(Data);
                     }
                  } else {
                     var1.error((TokeniserState)this);
                     var1.transition(DoctypePublicIdentifier_singleQuoted);
                  }
               } else {
                  var1.error((TokeniserState)this);
                  var1.transition(DoctypePublicIdentifier_doubleQuoted);
               }
            } else {
               var1.transition(BeforeDoctypePublicIdentifier);
            }

         }
      };
      AfterDoctypePublicKeyword = var42;
      TokeniserState var66 = new TokeniserState("BeforeDoctypePublicIdentifier", 55) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r' && var3 != ' ') {
               if (var3 != '"') {
                  if (var3 != '\'') {
                     if (var3 != '>') {
                        if (var3 != '\uffff') {
                           var1.error((TokeniserState)this);
                           var1.doctypePending.forceQuirks = true;
                           var1.transition(BogusDoctype);
                        } else {
                           var1.eofError(this);
                           var1.doctypePending.forceQuirks = true;
                           var1.emitDoctypePending();
                           var1.transition(Data);
                        }
                     } else {
                        var1.error((TokeniserState)this);
                        var1.doctypePending.forceQuirks = true;
                        var1.emitDoctypePending();
                        var1.transition(Data);
                     }
                  } else {
                     var1.transition(DoctypePublicIdentifier_singleQuoted);
                  }
               } else {
                  var1.transition(DoctypePublicIdentifier_doubleQuoted);
               }
            }

         }
      };
      BeforeDoctypePublicIdentifier = var66;
      TokeniserState var44 = new TokeniserState("DoctypePublicIdentifier_doubleQuoted", 56) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != 0) {
               if (var3 != '"') {
                  if (var3 != '>') {
                     if (var3 != '\uffff') {
                        var1.doctypePending.publicIdentifier.append(var3);
                     } else {
                        var1.eofError(this);
                        var1.doctypePending.forceQuirks = true;
                        var1.emitDoctypePending();
                        var1.transition(Data);
                     }
                  } else {
                     var1.error((TokeniserState)this);
                     var1.doctypePending.forceQuirks = true;
                     var1.emitDoctypePending();
                     var1.transition(Data);
                  }
               } else {
                  var1.transition(AfterDoctypePublicIdentifier);
               }
            } else {
               var1.error((TokeniserState)this);
               var1.doctypePending.publicIdentifier.append('�');
            }

         }
      };
      DoctypePublicIdentifier_doubleQuoted = var44;
      TokeniserState var30 = new TokeniserState("DoctypePublicIdentifier_singleQuoted", 57) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != 0) {
               if (var3 != '\'') {
                  if (var3 != '>') {
                     if (var3 != '\uffff') {
                        var1.doctypePending.publicIdentifier.append(var3);
                     } else {
                        var1.eofError(this);
                        var1.doctypePending.forceQuirks = true;
                        var1.emitDoctypePending();
                        var1.transition(Data);
                     }
                  } else {
                     var1.error((TokeniserState)this);
                     var1.doctypePending.forceQuirks = true;
                     var1.emitDoctypePending();
                     var1.transition(Data);
                  }
               } else {
                  var1.transition(AfterDoctypePublicIdentifier);
               }
            } else {
               var1.error((TokeniserState)this);
               var1.doctypePending.publicIdentifier.append('�');
            }

         }
      };
      DoctypePublicIdentifier_singleQuoted = var30;
      TokeniserState var19 = new TokeniserState("AfterDoctypePublicIdentifier", 58) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r' && var3 != ' ') {
               if (var3 != '"') {
                  if (var3 != '\'') {
                     if (var3 != '>') {
                        if (var3 != '\uffff') {
                           var1.error((TokeniserState)this);
                           var1.doctypePending.forceQuirks = true;
                           var1.transition(BogusDoctype);
                        } else {
                           var1.eofError(this);
                           var1.doctypePending.forceQuirks = true;
                           var1.emitDoctypePending();
                           var1.transition(Data);
                        }
                     } else {
                        var1.emitDoctypePending();
                        var1.transition(Data);
                     }
                  } else {
                     var1.error((TokeniserState)this);
                     var1.transition(DoctypeSystemIdentifier_singleQuoted);
                  }
               } else {
                  var1.error((TokeniserState)this);
                  var1.transition(DoctypeSystemIdentifier_doubleQuoted);
               }
            } else {
               var1.transition(BetweenDoctypePublicAndSystemIdentifiers);
            }

         }
      };
      AfterDoctypePublicIdentifier = var19;
      TokeniserState var65 = new TokeniserState("BetweenDoctypePublicAndSystemIdentifiers", 59) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r' && var3 != ' ') {
               if (var3 != '"') {
                  if (var3 != '\'') {
                     if (var3 != '>') {
                        if (var3 != '\uffff') {
                           var1.error((TokeniserState)this);
                           var1.doctypePending.forceQuirks = true;
                           var1.transition(BogusDoctype);
                        } else {
                           var1.eofError(this);
                           var1.doctypePending.forceQuirks = true;
                           var1.emitDoctypePending();
                           var1.transition(Data);
                        }
                     } else {
                        var1.emitDoctypePending();
                        var1.transition(Data);
                     }
                  } else {
                     var1.error((TokeniserState)this);
                     var1.transition(DoctypeSystemIdentifier_singleQuoted);
                  }
               } else {
                  var1.error((TokeniserState)this);
                  var1.transition(DoctypeSystemIdentifier_doubleQuoted);
               }
            }

         }
      };
      BetweenDoctypePublicAndSystemIdentifiers = var65;
      TokeniserState var0 = new TokeniserState("AfterDoctypeSystemKeyword", 60) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r' && var3 != ' ') {
               if (var3 != '"') {
                  if (var3 != '\'') {
                     if (var3 != '>') {
                        if (var3 != '\uffff') {
                           var1.error((TokeniserState)this);
                           var1.doctypePending.forceQuirks = true;
                           var1.emitDoctypePending();
                        } else {
                           var1.eofError(this);
                           var1.doctypePending.forceQuirks = true;
                           var1.emitDoctypePending();
                           var1.transition(Data);
                        }
                     } else {
                        var1.error((TokeniserState)this);
                        var1.doctypePending.forceQuirks = true;
                        var1.emitDoctypePending();
                        var1.transition(Data);
                     }
                  } else {
                     var1.error((TokeniserState)this);
                     var1.transition(DoctypeSystemIdentifier_singleQuoted);
                  }
               } else {
                  var1.error((TokeniserState)this);
                  var1.transition(DoctypeSystemIdentifier_doubleQuoted);
               }
            } else {
               var1.transition(BeforeDoctypeSystemIdentifier);
            }

         }
      };
      AfterDoctypeSystemKeyword = var0;
      TokeniserState var45 = new TokeniserState("BeforeDoctypeSystemIdentifier", 61) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r' && var3 != ' ') {
               if (var3 != '"') {
                  if (var3 != '\'') {
                     if (var3 != '>') {
                        if (var3 != '\uffff') {
                           var1.error((TokeniserState)this);
                           var1.doctypePending.forceQuirks = true;
                           var1.transition(BogusDoctype);
                        } else {
                           var1.eofError(this);
                           var1.doctypePending.forceQuirks = true;
                           var1.emitDoctypePending();
                           var1.transition(Data);
                        }
                     } else {
                        var1.error((TokeniserState)this);
                        var1.doctypePending.forceQuirks = true;
                        var1.emitDoctypePending();
                        var1.transition(Data);
                     }
                  } else {
                     var1.transition(DoctypeSystemIdentifier_singleQuoted);
                  }
               } else {
                  var1.transition(DoctypeSystemIdentifier_doubleQuoted);
               }
            }

         }
      };
      BeforeDoctypeSystemIdentifier = var45;
      TokeniserState var12 = new TokeniserState("DoctypeSystemIdentifier_doubleQuoted", 62) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != 0) {
               if (var3 != '"') {
                  if (var3 != '>') {
                     if (var3 != '\uffff') {
                        var1.doctypePending.systemIdentifier.append(var3);
                     } else {
                        var1.eofError(this);
                        var1.doctypePending.forceQuirks = true;
                        var1.emitDoctypePending();
                        var1.transition(Data);
                     }
                  } else {
                     var1.error((TokeniserState)this);
                     var1.doctypePending.forceQuirks = true;
                     var1.emitDoctypePending();
                     var1.transition(Data);
                  }
               } else {
                  var1.transition(AfterDoctypeSystemIdentifier);
               }
            } else {
               var1.error((TokeniserState)this);
               var1.doctypePending.systemIdentifier.append('�');
            }

         }
      };
      DoctypeSystemIdentifier_doubleQuoted = var12;
      TokeniserState var18 = new TokeniserState("DoctypeSystemIdentifier_singleQuoted", 63) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != 0) {
               if (var3 != '\'') {
                  if (var3 != '>') {
                     if (var3 != '\uffff') {
                        var1.doctypePending.systemIdentifier.append(var3);
                     } else {
                        var1.eofError(this);
                        var1.doctypePending.forceQuirks = true;
                        var1.emitDoctypePending();
                        var1.transition(Data);
                     }
                  } else {
                     var1.error((TokeniserState)this);
                     var1.doctypePending.forceQuirks = true;
                     var1.emitDoctypePending();
                     var1.transition(Data);
                  }
               } else {
                  var1.transition(AfterDoctypeSystemIdentifier);
               }
            } else {
               var1.error((TokeniserState)this);
               var1.doctypePending.systemIdentifier.append('�');
            }

         }
      };
      DoctypeSystemIdentifier_singleQuoted = var18;
      TokeniserState var41 = new TokeniserState("AfterDoctypeSystemIdentifier", 64) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r' && var3 != ' ') {
               if (var3 != '>') {
                  if (var3 != '\uffff') {
                     var1.error((TokeniserState)this);
                     var1.transition(BogusDoctype);
                  } else {
                     var1.eofError(this);
                     var1.doctypePending.forceQuirks = true;
                     var1.emitDoctypePending();
                     var1.transition(Data);
                  }
               } else {
                  var1.emitDoctypePending();
                  var1.transition(Data);
               }
            }

         }
      };
      AfterDoctypeSystemIdentifier = var41;
      TokeniserState var1 = new TokeniserState("BogusDoctype", 65) {
         void read(Tokeniser var1, CharacterReader var2) {
            char var3 = var2.consume();
            if (var3 != '>') {
               if (var3 == '\uffff') {
                  var1.emitDoctypePending();
                  var1.transition(Data);
               }
            } else {
               var1.emitDoctypePending();
               var1.transition(Data);
            }

         }
      };
      BogusDoctype = var1;
      TokeniserState var55 = new TokeniserState("CdataSection", 66) {
         void read(Tokeniser var1, CharacterReader var2) {
            String var3 = var2.consumeTo("]]>");
            var1.dataBuffer.append(var3);
            if (var2.matchConsume("]]>") || var2.isEmpty()) {
               var1.emit((Token)(new Token.CData(var1.dataBuffer.toString())));
               var1.transition(Data);
            }

         }
      };
      CdataSection = var55;
      $VALUES = new TokeniserState[]{var26, var48, var34, var9, var52, var46, var2, var20, var64, var35, var53, var51, var40, var39, var56, var17, var33, var63, var61, var60, var15, var21, var29, var54, var36, var10, var13, var59, var22, var57, var24, var47, var27, var50, var43, var11, var37, var38, var4, var7, var3, var32, var58, var8, var16, var5, var6, var28, var31, var25, var49, var62, var14, var23, var42, var66, var44, var30, var19, var65, var0, var45, var12, var18, var41, var1, var55};
      attributeSingleValueCharsSorted = new char[]{'\u0000', '&', '\''};
      attributeDoubleValueCharsSorted = new char[]{'\u0000', '"', '&'};
      attributeNameCharsSorted = new char[]{'\u0000', '\t', '\n', '\f', '\r', ' ', '"', '\'', '/', '<', '=', '>'};
      attributeValueUnquoted = new char[]{'\u0000', '\t', '\n', '\f', '\r', ' ', '"', '&', '\'', '<', '=', '>', '`'};
      replacementStr = String.valueOf('�');
   }

   private TokeniserState() {
   }

   // $FF: synthetic method
   TokeniserState(Object var3) {
      this();
   }

   private static void handleDataDoubleEscapeTag(Tokeniser var0, CharacterReader var1, TokeniserState var2, TokeniserState var3) {
      if (var1.matchesLetter()) {
         String var5 = var1.consumeLetterSequence();
         var0.dataBuffer.append(var5);
         var0.emit(var5);
      } else {
         char var4 = var1.consume();
         if (var4 != '\t' && var4 != '\n' && var4 != '\f' && var4 != '\r' && var4 != ' ' && var4 != '/' && var4 != '>') {
            var1.unconsume();
            var0.transition(var3);
         } else {
            if (var0.dataBuffer.toString().equals("script")) {
               var0.transition(var2);
            } else {
               var0.transition(var3);
            }

            var0.emit(var4);
         }

      }
   }

   private static void handleDataEndTag(Tokeniser var0, CharacterReader var1, TokeniserState var2) {
      if (var1.matchesLetter()) {
         String var9 = var1.consumeLetterSequence();
         var0.tagPending.appendTagName(var9);
         var0.dataBuffer.append(var9);
      } else {
         boolean var5 = false;
         boolean var7 = var0.isAppropriateEndTagToken();
         boolean var6 = true;
         boolean var4 = var6;
         if (var7) {
            var4 = var6;
            if (!var1.isEmpty()) {
               char var3 = var1.consume();
               if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r' && var3 != ' ') {
                  if (var3 != '/') {
                     if (var3 != '>') {
                        var0.dataBuffer.append(var3);
                        var4 = true;
                     } else {
                        var0.emitTagPending();
                        var0.transition(Data);
                        var4 = var5;
                     }
                  } else {
                     var0.transition(SelfClosingStartTag);
                     var4 = var5;
                  }
               } else {
                  var0.transition(BeforeAttributeName);
                  var4 = var5;
               }
            }
         }

         if (var4) {
            StringBuilder var8 = new StringBuilder();
            var8.append("</");
            var8.append(var0.dataBuffer.toString());
            var0.emit(var8.toString());
            var0.transition(var2);
         }

      }
   }

   private static void readCharRef(Tokeniser var0, TokeniserState var1) {
      int[] var2 = var0.consumeCharacterReference((Character)null, false);
      if (var2 == null) {
         var0.emit('&');
      } else {
         var0.emit(var2);
      }

      var0.transition(var1);
   }

   private static void readData(Tokeniser var0, CharacterReader var1, TokeniserState var2, TokeniserState var3) {
      char var4 = var1.current();
      if (var4 != 0) {
         if (var4 != '<') {
            if (var4 != '\uffff') {
               var0.emit(var1.consumeToAny('<', '\u0000'));
            } else {
               var0.emit((Token)(new Token.EOF()));
            }
         } else {
            var0.advanceTransition(var3);
         }
      } else {
         var0.error(var2);
         var1.advance();
         var0.emit('�');
      }

   }

   private static void readEndTag(Tokeniser var0, CharacterReader var1, TokeniserState var2, TokeniserState var3) {
      if (var1.matchesLetter()) {
         var0.createTagPending(false);
         var0.transition(var2);
      } else {
         var0.emit("</");
         var0.transition(var3);
      }

   }

   abstract void read(Tokeniser var1, CharacterReader var2);
}
