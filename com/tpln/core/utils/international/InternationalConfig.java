package com.tpln.core.utils.international;

import com.tpln.core.storage.TPS;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\be\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010i\u001a\u00020j2\b\u0010k\u001a\u0004\u0018\u00010\u0004H\u0007J\b\u0010l\u001a\u00020mH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006n"},
   d2 = {"Lcom/tpln/core/utils/international/InternationalConfig;", "", "()V", "ACCOUNT_RENEWAL", "", "ACTIVITY_CENTER", "ACTIVITY_MSG", "ANSWER_PAPER", "BOOKS", "BOOK_OPTIONAL", "BOOK_PASSBOOK", "CALL", "CLOSE_CHECK_MP3", "CLOSE_GUIDE_VIDEO", "CLOSE_TRANSLATION", "CONTACT_WITH_US", "CONTINUOUS_DAYS", "COUNTRY_CODE", "DAILY_STORY", "DETECTION", "EL", "EN_FLASH_CARD", "ERROR_CORRECTION", "ETI", "ETP", "ETP2", "ETP3", "ETP4", "ETP5", "ETPVIDEOANDAUDIO", "EXAM_LISTENING", "EXAM_WORDS", "GOLD_SYSTEM", "GRAB_GOLD", "GRAMMAR", "GROWTH_SPACE", "GoogleTTS", "HABIT_CLOCK", "IDUB", "INFOSETVOICE", "INITIATION", "INITIATION4", "INITIATIONVIDEOANDAUDIO", "INITIATION_PASSBOOK", "INTENSIVE_BOOK", "INTENSIVE_BOOK_MP3", "I_HEAR", "KNOWLEDGE", "KNOWLEDGE_EXERCISE", "KNOWLEDGE_LISTEN_TRAIN", "KNOWLEDGE_WORDS_TRAIN", "LANGUAGESET", "LEARNING_SCHEDULES", "MAILBOX", "MATCH_READ", "MED_MODEL", "MYDAILY", "NOVICE_GUIDE", "ORAL", "OTHER_APPLICATION", "PICTURESTREASUREAUDIO", "PLANNER", "QUESTION_GUIDE", "READ_ACTIVITY", "READ_SILENTLY", "REPAIR", "SELECT_ENG_LANGUAGE", "SELECT_HK_LANGUAGE", "SELECT_JP_LANGUAGE", "SELECT_TH_LANGUAGE", "SELECT_TW_LANGUAGE", "SKILL", "STUDENT_COMPOSITION", "STUDENT_TASK", "STUDY_METHOD", "STUDY_REPORT", "TEACHER_COMMENT", "TEACHER_PLATFORM", "TEACHING_MATERIAL", "TIMEZONE", "TIME_ZONE_ID", "VIDEO", "WEEKEND_CINEMA", "WORD_CLICK_TRANSLATION", "deepReadSpeed", "etpSchoolLevel", "growParadise", "iComposition", "iEnSprint", "iEnSprint4Level", "iEnSprint6Level", "iEnSprintIELTSl", "iEnSprintMBA", "iEnSprintPostgraduate", "iEnSprintSchool", "iEnSprintTOEFL", "iEtpListin", "initiationSchoolLevel", "listenerParsing", "mathEntrance", "rechargeEntry", "showRegisterPhone", "speededUp", "swapOneSwap", "useNettyOptimize", "getStatus", "", "key", "removeStatus", "", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class InternationalConfig {
   public static final String ACCOUNT_RENEWAL = "accountRenewal";
   public static final String ACTIVITY_CENTER = "activityCenter";
   public static final String ACTIVITY_MSG = "activityMsg";
   public static final String ANSWER_PAPER = "answerPaper";
   public static final String BOOKS = "Books";
   public static final String BOOK_OPTIONAL = "bookOptional";
   public static final String BOOK_PASSBOOK = "bookPassbook";
   public static final String CALL = "call";
   public static final String CLOSE_CHECK_MP3 = "closeCheckMp3";
   public static final String CLOSE_GUIDE_VIDEO = "closeGuideVideo";
   public static final String CLOSE_TRANSLATION = "closeTranslation";
   public static final String CONTACT_WITH_US = "contactWithUs";
   public static final String CONTINUOUS_DAYS = "continuousDays";
   public static final String COUNTRY_CODE = "countryCode";
   public static final String DAILY_STORY = "dailyStory";
   public static final String DETECTION = "detection";
   public static final String EL = "elVideoDetail";
   public static final String EN_FLASH_CARD = "englishFlashCard";
   public static final String ERROR_CORRECTION = "errorCorrection";
   public static final String ETI = "ETI";
   public static final String ETP = "ETP";
   public static final String ETP2 = "ETP2";
   public static final String ETP3 = "ETP3";
   public static final String ETP4 = "ETP4";
   public static final String ETP5 = "ETP5";
   public static final String ETPVIDEOANDAUDIO = "etpVideoAndAudio";
   public static final String EXAM_LISTENING = "examListening";
   public static final String EXAM_WORDS = "examWords";
   public static final String GOLD_SYSTEM = "goldSystem";
   public static final String GRAB_GOLD = "grabGold";
   public static final String GRAMMAR = "grammar";
   public static final String GROWTH_SPACE = "growthSpace";
   public static final String GoogleTTS = "googleTTS";
   public static final String HABIT_CLOCK = "habitClock";
   public static final String IDUB = "IDUB";
   public static final String INFOSETVOICE = "perfectInfoVoice";
   public static final String INITIATION = "initiation";
   public static final String INITIATION4 = "initiation4";
   public static final String INITIATIONVIDEOANDAUDIO = "initiationVideoAndAudio";
   public static final String INITIATION_PASSBOOK = "initiationPassbook";
   public static final InternationalConfig INSTANCE = new InternationalConfig();
   public static final String INTENSIVE_BOOK = "intensiveBook";
   public static final String INTENSIVE_BOOK_MP3 = "intensiveBookGuideMp3";
   public static final String I_HEAR = "ihear";
   public static final String KNOWLEDGE = "knowledge";
   public static final String KNOWLEDGE_EXERCISE = "knowledgeExercise";
   public static final String KNOWLEDGE_LISTEN_TRAIN = "knowledgeListen";
   public static final String KNOWLEDGE_WORDS_TRAIN = "knowledgeListen";
   public static final String LANGUAGESET = "languageSet";
   public static final String LEARNING_SCHEDULES = "learningSchedules";
   public static final String MAILBOX = "mailbox";
   public static final String MATCH_READ = "matchRead";
   public static final String MED_MODEL = "medModel";
   public static final String MYDAILY = "dailyThink";
   public static final String NOVICE_GUIDE = "noviceGuide";
   public static final String ORAL = "oral";
   public static final String OTHER_APPLICATION = "otherApplication";
   public static final String PICTURESTREASUREAUDIO = "picturesTreasureAudio";
   public static final String PLANNER = "planner";
   public static final String QUESTION_GUIDE = "questionGuide";
   public static final String READ_ACTIVITY = "readActivity";
   public static final String READ_SILENTLY = "silenceRead";
   public static final String REPAIR = "repair";
   public static final String SELECT_ENG_LANGUAGE = "isSelectEngLanguage";
   public static final String SELECT_HK_LANGUAGE = "isSelectHKLanguage";
   public static final String SELECT_JP_LANGUAGE = "isSelectJPLanguage";
   public static final String SELECT_TH_LANGUAGE = "isSelectTHLanguage";
   public static final String SELECT_TW_LANGUAGE = "isSelectTWLanguage";
   public static final String SKILL = "skill";
   public static final String STUDENT_COMPOSITION = "studentComposition";
   public static final String STUDENT_TASK = "studentTask";
   public static final String STUDY_METHOD = "studyMethod";
   public static final String STUDY_REPORT = "studyReport";
   public static final String TEACHER_COMMENT = "teacherComment";
   public static final String TEACHER_PLATFORM = "teacherPlatform";
   public static final String TEACHING_MATERIAL = "teachingMaterial";
   public static final String TIMEZONE = "timeZone";
   public static final String TIME_ZONE_ID = "timeZoneId";
   public static final String VIDEO = "video";
   public static final String WEEKEND_CINEMA = "weekendCinema";
   public static final String WORD_CLICK_TRANSLATION = "wordClickTranslation";
   public static final String deepReadSpeed = "deepReadSpeed";
   public static final String etpSchoolLevel = "etpSchoolLevel";
   public static final String growParadise = "growParadise";
   public static final String iComposition = "iComposition";
   public static final String iEnSprint = "iEnSprint";
   public static final String iEnSprint4Level = "iEnSprint4Level";
   public static final String iEnSprint6Level = "iEnSprint6Level";
   public static final String iEnSprintIELTSl = "iEnSprintIELTS";
   public static final String iEnSprintMBA = "iEnSprintMBA";
   public static final String iEnSprintPostgraduate = "iEnSprintPostgraduate";
   public static final String iEnSprintSchool = "iEnSprintSchool";
   public static final String iEnSprintTOEFL = "iEnSprintTOEFL";
   public static final String iEtpListin = "etplistening";
   public static final String initiationSchoolLevel = "initiationSchoolLevel";
   public static final String listenerParsing = "listenerParsing";
   public static final String mathEntrance = "mathEntrance";
   public static final String rechargeEntry = "rechargeEntry";
   public static final String showRegisterPhone = "showRegisterPhone";
   public static final String speededUp = "speededUp";
   public static final String swapOneSwap = "swapOneSwap";
   public static final String useNettyOptimize = "useNettyOptimize";

   private InternationalConfig() {
   }

   @JvmStatic
   public static final boolean getStatus(String var0) {
      return (Boolean)TPS.INSTANCE.get(var0, true);
   }

   @JvmStatic
   public static final void removeStatus() {
      TPS.INSTANCE.remove("errorCorrection");
      TPS.INSTANCE.remove("repair");
      TPS.INSTANCE.remove("skill");
      TPS.INSTANCE.remove("video");
      TPS.INSTANCE.remove("readActivity");
      TPS.INSTANCE.remove("mailbox");
      TPS.INSTANCE.remove("dailyThink");
      TPS.INSTANCE.remove("studentTask");
      TPS.INSTANCE.remove("habitClock");
      TPS.INSTANCE.remove("call");
      TPS.INSTANCE.remove("otherApplication");
      TPS.INSTANCE.remove("ihear");
      TPS.INSTANCE.remove("noviceGuide");
      TPS.INSTANCE.remove("studyMethod");
      TPS.INSTANCE.remove("questionGuide");
      TPS.INSTANCE.remove("oral");
      TPS.INSTANCE.remove("knowledge");
      TPS.INSTANCE.remove("answerPaper");
      TPS.INSTANCE.remove("matchRead");
      TPS.INSTANCE.remove("teachingMaterial");
      TPS.INSTANCE.remove("grammar");
      TPS.INSTANCE.remove("activityMsg");
      TPS.INSTANCE.remove("knowledgeExercise");
      TPS.INSTANCE.remove("languageSet");
      TPS.INSTANCE.remove("etpVideoAndAudio");
      TPS.INSTANCE.remove("initiationVideoAndAudio");
      TPS.INSTANCE.remove("timeZone");
      TPS.INSTANCE.remove("perfectInfoVoice");
      TPS.INSTANCE.remove("accountRenewal");
      TPS.INSTANCE.remove("dailyStory");
      TPS.INSTANCE.remove("bookOptional");
      TPS.INSTANCE.remove("teacherComment");
      TPS.INSTANCE.remove("studentComposition");
      TPS.INSTANCE.remove("silenceRead");
      TPS.INSTANCE.remove("intensiveBook");
      TPS.INSTANCE.remove("growthSpace");
      TPS.INSTANCE.remove("elVideoDetail");
      TPS.INSTANCE.remove("picturesTreasureAudio");
      TPS.INSTANCE.remove("wordClickTranslation");
      TPS.INSTANCE.remove("isSelectEngLanguage");
      TPS.INSTANCE.remove("isSelectTHLanguage");
      TPS.INSTANCE.remove("isSelectTWLanguage");
      TPS.INSTANCE.remove("isSelectHKLanguage");
      TPS.INSTANCE.remove("isSelectJPLanguage");
      TPS.INSTANCE.remove("intensiveBookGuideMp3");
      TPS.INSTANCE.remove("closeTranslation");
      TPS.INSTANCE.remove("closeCheckMp3");
      TPS.INSTANCE.remove("closeGuideVideo");
      TPS.INSTANCE.remove("medModel");
      TPS.INSTANCE.remove("englishFlashCard");
      TPS.INSTANCE.remove("examWords");
      TPS.INSTANCE.remove("examListening");
      TPS.INSTANCE.remove("ETI");
      TPS.INSTANCE.remove("ETP2");
      TPS.INSTANCE.remove("ETP3");
      TPS.INSTANCE.remove("ETP4");
      TPS.INSTANCE.remove("ETP5");
      TPS.INSTANCE.remove("grabGold");
      TPS.INSTANCE.remove("studyReport");
      TPS.INSTANCE.remove("goldSystem");
      TPS.INSTANCE.remove("continuousDays");
      TPS.INSTANCE.remove("weekendCinema");
      TPS.INSTANCE.remove("ETP");
      TPS.INSTANCE.remove("initiation");
      TPS.INSTANCE.remove("iComposition");
      TPS.INSTANCE.remove("etpSchoolLevel");
      TPS.INSTANCE.remove("initiationSchoolLevel");
      TPS.INSTANCE.remove("iEnSprint");
      TPS.INSTANCE.remove("initiation4");
      TPS.INSTANCE.remove("activityCenter");
      TPS.INSTANCE.remove("iEnSprint4Level");
      TPS.INSTANCE.remove("iEnSprint6Level");
      TPS.INSTANCE.remove("iEnSprintPostgraduate");
      TPS.INSTANCE.remove("growParadise");
      TPS.INSTANCE.remove("mathEntrance");
      TPS.INSTANCE.remove("iEnSprintMBA");
      TPS.INSTANCE.remove("listenerParsing");
      TPS.INSTANCE.remove("swapOneSwap");
      TPS.INSTANCE.remove("iEnSprintSchool");
      TPS.INSTANCE.remove("planner");
      TPS.INSTANCE.remove("learningSchedules");
      TPS.INSTANCE.remove("initiationPassbook");
      TPS.INSTANCE.remove("bookPassbook");
      TPS.INSTANCE.remove("Books");
      TPS.INSTANCE.remove("contactWithUs");
      TPS.INSTANCE.remove("iEnSprintTOEFL");
      TPS.INSTANCE.remove("iEnSprintIELTS");
      TPS.INSTANCE.remove("useNettyOptimize");
      TPS.INSTANCE.remove("teacherPlatform");
      TPS.INSTANCE.remove("rechargeEntry");
      TPS.INSTANCE.remove("IDUB");
      TPS.INSTANCE.remove("deepReadSpeed");
      TPS.INSTANCE.remove("detection");
      TPS.INSTANCE.remove("etplistening");
      TPS.INSTANCE.remove("googleTTS");
      TPS.INSTANCE.remove("speededUp");
      TPS.INSTANCE.remove("showRegisterPhone");
   }
}
