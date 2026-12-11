package com.hz.core;

import androidx.core.view.InputDeviceCompat;
import com.hz.actor.Mercenary;
import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.battle.Battle;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.Control;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameWorld;
import com.hz.main.WorldMessage;
import com.hz.string.PowerString;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class Define {
    public static final byte ACTOR_LEAVE_TYPE_BACKTOLIST = 1;
    public static final byte ACTOR_LEAVE_TYPE_BACKTOLOGIN = 3;
    public static final byte ACTOR_LEAVE_TYPE_BACKTOLOGINLIST = 2;
    public static final byte ACTOR_LEAVE_TYPE_KICKTOLIST = 4;
    public static final byte ACTOR_LEAVE_TYPE_KICKTOLOGIN = 5;
    public static final byte ACTOR_LEAVE_TYPE_SELFKICK = 6;
    public static final byte ACTOR_LEAVE_TYPE_SESSIONCLOSE = 7;
    public static final int ADMIN_1 = 1;
    public static final int ADMIN_2 = 2;
    public static final int ADMIN_3 = 3;
    public static final int ADMIN_4 = 4;
    public static final int ADMIN_MAX = 10;
    public static final int AI_ESCAPE = 16;
    public static final int AI_HATE_MAX = 2;
    public static final int AI_HATE_MIN = 1;
    public static final int AI_HP_MAX_ENEMY = 4;
    public static final int AI_HP_MAX_FRIEND = 8;
    public static final int AI_HP_MIN_ENEMY = 3;
    public static final int AI_HP_MIN_FRIEND = 7;
    public static final int AI_RAND_ALL_ALIVE = 15;
    public static final int AI_RAND_ENEMY = 11;
    public static final int AI_RAND_FRIEND = 12;
    public static final int AI_RAND_FRIEND_DEAD = 14;
    public static final int AI_SELF = 13;
    public static final int AI_SPEED_MAX_ENEMY = 6;
    public static final int AI_SPEED_MAX_FRIEND = 10;
    public static final int AI_SPEED_MIN_ENEMY = 5;
    public static final int AI_SPEED_MIN_FRIEND = 9;
    public static final byte ANIME_ALL = 1;
    public static final byte ANIME_FRONT = 3;
    public static final byte ANIME_NORMAL = 0;
    public static final byte ANIME_POINT = 2;
    public static final byte ANIME_TYPE_BACKUP = 3;
    public static final byte ANIME_TYPE_MAGIC = 1;
    public static final byte ANIME_TYPE_PHYSIC = 0;
    public static final byte ANIME_TYPE_USE_ITEM = 2;
    public static final byte ATKTYPE_AGI = 2;
    public static final byte ATKTYPE_BLESS = 6;
    public static final byte ATKTYPE_CURSE = 5;
    public static final byte ATKTYPE_MAGIC = 4;
    public static final byte ATKTYPE_RANGE_AGI = 3;
    public static final byte ATKTYPE_RANGE_STR = 1;
    public static final byte ATKTYPE_STR = 0;
    public static final int BACK_ERROR_DUR = -400;
    public static final int BACK_ERROR_HIGH_KEY3 = -48;
    public static final int BACK_ERROR_HIGH_KEY4 = -47;
    public static final int BACK_ERROR_IDENTIFY_KEY = -49;
    public static final int BACK_ERROR_JUMP_SHOP = -100;
    public static final int BACK_ERROR_NULL_HAND = -401;
    public static final byte BAG_CHECKUP_RESULT_ASK = 3;
    public static final byte BAG_CHECKUP_RESULT_NEW = 1;
    public static final byte BAG_CHECKUP_RESULT_UPDATE = 2;
    public static final byte BALL_WEAPON_ID_AREA = 25;
    public static final byte BALL_WEAPON_ID_ONEHAND_GUN = 26;
    public static final byte BALL_WEAPON_ID_ONEHAND_HAMMER = 28;
    public static final byte BALL_WEAPON_ID_TWOHAND_FAN = 30;
    public static final byte BALL_WEAPON_ID_TWOHAND_GUN = 27;
    public static final byte BALL_WEAPON_ID_TWOHAND_HAMMER = 29;
    public static final byte BATTLE_BOSS = 1;
    private static final short BATTLE_NET_END = 15000;
    private static final short BATTLE_NET_START = 10000;
    public static final byte BATTLE_NORMAL = 0;
    public static final byte BATTLE_NPC = 2;
    public static final byte BATTLE_VIP = 3;
    public static final byte BIND_SETTING_12114 = 2;
    public static final byte BIND_SETTING_FUNCTION_BIND = 4;
    public static final byte BIND_SETTING_FUNCTION_CLEAN = 3;
    public static final byte BIND_SETTING_FUNCTION_FIND = 2;
    public static final byte BIND_SETTING_FUNCTION_RESET = 1;
    public static final byte BIND_SETTING_SMS = 1;
    public static final byte BUFFER_ADD_HP = 13;
    public static final byte BUFFER_ADD_MP = 12;
    public static final byte BUFFER_ATTR_DOWN = 4;
    public static final byte BUFFER_ATTR_UP = 11;
    public static final byte BUFFER_BLOCK_SKILL = 6;
    public static final byte BUFFER_BLOCK_TALK = 5;
    public static final byte BUFFER_BLOOD = 3;
    public static final byte BUFFER_BURN = 2;
    public static final byte BUFFER_CHAO = 9;
    public static final byte BUFFER_DIE_CANNOT_RELIVE = 30;
    public static final byte BUFFER_HIDE = 14;
    public static final byte BUFFER_INVINCIBLE = 21;
    public static final byte BUFFER_NONE = 0;
    public static final byte BUFFER_POISON = 1;
    public static final byte BUFFER_RESIST_CHAO = 19;
    public static final byte BUFFER_RESIST_DEBUFF = 20;
    public static final byte BUFFER_RESIST_DIE_1HP = 27;
    public static final byte BUFFER_RESIST_DIE_DELAY = 29;
    public static final byte BUFFER_RESIST_DIE_FULLHP = 28;
    public static final byte BUFFER_RESIST_MAGIC = 15;
    public static final byte BUFFER_RESIST_PHYSIC = 16;
    public static final byte BUFFER_RESIST_SILENCE = 17;
    public static final byte BUFFER_RESIST_SKILL = 23;
    public static final byte BUFFER_RESIST_SNEER = 32;
    public static final byte BUFFER_RESIST_STUN = 18;
    public static final byte BUFFER_RESIST_TALK = 22;
    public static final byte BUFFER_RESIST_WEAK = 24;
    public static final byte BUFFER_SILENCE = 7;
    public static final byte BUFFER_SNEER = 31;
    public static final byte BUFFER_STUN = 8;
    public static final byte BUFFER_TYPE_BUFF = 25;
    public static final byte BUFFER_TYPE_DEBUFF = 26;
    public static final byte BUFFER_WEAK = 10;
    public static final byte BUILDING_CAMP = 2;
    public static final byte BUILDING_FACTORY_IRON = 6;
    public static final byte BUILDING_FACTORY_STONE = 5;
    public static final byte BUILDING_FACTORY_WOOD = 4;
    public static final byte BUILDING_HOUSE = 3;
    public static final byte BUILDING_NONE = 0;
    public static final byte BUILDING_PALACE = 1;
    public static final byte BUILDING_SHOP_ARMOR = 13;
    public static final byte BUILDING_SHOP_ITEM = 11;
    public static final byte BUILDING_SHOP_WEAPON = 12;
    public static final byte BUILDING_SKILLSHOP_EAST_KNIGHT = 7;
    public static final byte BUILDING_SKILLSHOP_EAST_MASTER = 8;
    public static final byte BUILDING_SKILLSHOP_WEST_KNIGHT = 9;
    public static final byte BUILDING_SKILLSHOP_WEST_MASTER = 10;
    public static final int CHAT_TYPE_ALL = 10;
    public static final int CHAT_TYPE_COUNTRY = 3;
    public static final int CHAT_TYPE_MAP = 2;
    public static final int CHAT_TYPE_NOTHING = 11;
    public static final int CHAT_TYPE_PRIVATE = 5;
    public static final int CHAT_TYPE_SERVER = 8;
    public static final int CHAT_TYPE_SYSTEM = 6;
    public static final int CHAT_TYPE_TEAM = 4;
    public static final int CHAT_TYPE_UNION = 7;
    public static final int CHAT_TYPE_WORLD = 1;
    public static final byte CLIENT_TYPE_ANDROID = 2;
    public static final byte CLIENT_TYPE_ANDROID_NEW = 5;
    public static final byte CLIENT_TYPE_IOS = 3;
    public static final byte CLIENT_TYPE_IOS_NEW = 6;
    public static final byte CLIENT_TYPE_JAR = 1;
    public static final byte CLIENT_TYPE_JAR_NEW = 4;
    public static final byte CLIENT_TYPE_NULL = 0;
    public static final int CONDITION_HELP_RATE = 3;
    public static final int CONDITION_HP_BELOW = 1;
    public static final int CONDITION_HP_HIGH = 2;
    public static final int CONDITION_MONSTER_COUNT = 6;
    public static final int CONDITION_NONE = 0;
    public static final int CONDITION_PLAYER_COUNT = 5;
    public static final int CONDITION_ROUND = 4;
    public static final byte COUNTRY_COMMAND_ADD_ARMY = 6;
    public static final byte COUNTRY_COMMAND_ADD_ARMY_USELAND = 7;
    public static final byte COUNTRY_COMMAND_ADD_LAND = 5;
    public static final byte COUNTRY_COMMAND_ADD_PEOPLE = 4;
    public static final byte COUNTRY_COMMAND_ADD_PROSPERITY = 2;
    public static final byte COUNTRY_COMMAND_CHANGE_NAME = 1;
    public static final byte COUNTRY_COMMAND_CREATE_WAR = 10;
    public static final byte COUNTRY_COMMAND_KING_COMMAND = 9;
    public static final byte COUNTRY_COMMAND_NONE = 0;
    public static final byte COUNTRY_COMMAND_REFRESH_TASK = 8;
    public static final byte COUNTRY_COMMAND_TRANSFER_RESOURCE = 3;
    public static final int DATA_CITY = 32768;
    public static final int DATA_CLIENT_NEW = 524288;
    public static final int DATA_END = 32;
    public static final int DATA_FORMATION = 1048576;
    public static final int DATA_GUILD_MAP = 16384;
    public static final int DATA_MAP_IMAGE = 8192;
    public static final int DATA_MAP_MINI = 512;
    public static final int DATA_MAP_NORMAL = 256;
    public static final int DATA_MASTER_INFO = 2097152;
    public static final int DATA_MONSTER_GROUP = 2048;
    public static final int DATA_MONSTER_MODEL = 4096;
    public static final int DATA_NOTICE = 65536;
    public static final int DATA_NPC_BASE = 1024;
    public static final int DATA_PLAYER_DETAIL = 2;
    public static final int DATA_PLAYER_ITEM = 16;
    public static final int DATA_PLAYER_LIST_BASE = 64;
    public static final int DATA_PLAYER_LIST_EXTRA = 128;
    public static final int DATA_PLAYER_MISSION = 8;
    public static final int DATA_PLAYER_MISSION_BYTE = 4;
    public static final int DATA_PLAYER_SKILL = 32;
    public static final int DATA_SPRITE = 131072;
    public static final int DATA_SPRITE_MINI = 262144;
    public static final int DATA_TALENT_INFO = 16777216;
    public static final int DATA_TURN_MONSTER = 4194304;
    public static final byte DONATE_TYPE_IRON = 5;
    public static final byte DONATE_TYPE_MONEY1 = 2;
    public static final byte DONATE_TYPE_MONEY3 = 1;
    public static final byte DONATE_TYPE_STONE = 4;
    public static final byte DONATE_TYPE_WOOD = 3;
    public static final byte ERROR = -1;
    public static final short FURNACE_COUNTRY_START = 11020;
    public static final short FURNACE_END = 11040;
    public static final short FURNACE_START = 11001;
    public static final byte GAME_TYPE_FILP = 3;
    public static final byte GAME_TYPE_GUESS = 0;
    public static final byte GAME_TYPE_LINKUP = 2;
    public static final byte GAME_TYPE_PLUMBER = 1;
    public static final byte GRADE_0 = 0;
    public static final byte GRADE_1 = 1;
    public static final byte GRADE_2 = 2;
    public static final byte GRADE_3 = 3;
    public static final byte GRADE_4 = 4;
    public static final byte GRADE_5 = 5;
    public static final byte GUIDE_TYPE_COUNTRY = 3;
    public static final byte GUIDE_TYPE_CP = 1;
    public static final byte GUIDE_TYPE_EQUIP = 9;
    public static final byte GUIDE_TYPE_IDENTIFY = 15;
    public static final byte GUIDE_TYPE_ITEM_USE = 8;
    public static final byte GUIDE_TYPE_LEARN_SKILL = 6;
    public static final byte GUIDE_TYPE_LEVEL15_ASS = 10;
    public static final byte GUIDE_TYPE_LOTTERY_DRAW = 7;
    public static final byte GUIDE_TYPE_MAIL = 2;
    public static final byte GUIDE_TYPE_MAP = 4;
    public static final byte GUIDE_TYPE_MOSAIC = 12;
    public static final byte GUIDE_TYPE_NEW_LEARN_SKILL = 13;
    public static final byte GUIDE_TYPE_PET_EVOLVE = 5;
    public static final byte GUIDE_TYPE_PET_LEARN_SKILL = 14;
    public static final byte GUIDE_TYPE_SHOP = 11;
    public static final byte GUIDE_TYPE_SYNTHIS = 16;
    public static final int ID_PER_AREA = 50000000;
    public static final short IS_OPEN_TYPE_BATTLE = 11;
    public static final short IS_OPEN_TYPE_BONUS_ONLINE = 1;
    public static final short IS_OPEN_TYPE_BOSS_REWARD = 3;
    public static final short IS_OPEN_TYPE_CHARGE_ACTIVITY = 4;
    public static final short IS_OPEN_TYPE_COST_REWARD = 12;
    public static final short IS_OPEN_TYPE_DAILY = 22;
    public static final short IS_OPEN_TYPE_ENCHANT = 5;
    public static final short IS_OPEN_TYPE_FORMATION = 6;
    public static final short IS_OPEN_TYPE_FeedbackApp = 23;
    public static final short IS_OPEN_TYPE_LOTTERY_DRAW_NEW = 2;
    public static final short IS_OPEN_TYPE_MO9_POP = 8;
    public static final short IS_OPEN_TYPE_NOTICE = 21;
    public static final short IS_OPEN_TYPE_PLAYER_IDENTIFY = 9;
    public static final short IS_OPEN_TYPE_SHOWACTIVITYLIST = 26;
    public static final short IS_OPEN_TYPE_SHOWRELATION = 27;
    public static final short IS_OPEN_TYPE_SHOWREQUESTLIST = 25;
    public static final short IS_OPEN_TYPE_ShowPopupEvent = 24;
    public static final short IS_OPEN_TYPE_UPGRADE = 10;
    public static final short IS_OPEN_TYPE_WO = 7;
    public static final int ITEM_ID_BACKUP2 = 41105;
    public static final int ITEM_ID_BACKUP3 = 41106;
    public static final int ITEM_ID_BACKUP4 = 41107;
    public static final int ITEM_ID_BACKUP5 = 41108;
    public static final int ITEM_ID_CHANGE_NAME = 40016;
    public static final int ITEM_ID_CHANGE_SEX = 42000;
    public static final int ITEM_ID_COMMAND_BOOK = 40002;
    public static final int ITEM_ID_CP_POINT_ADD = 42001;
    public static final int ITEM_ID_FACE_END = 40249;
    public static final int ITEM_ID_FACE_START = 40200;
    public static final int ITEM_ID_HAIR_END = 40199;
    public static final int ITEM_ID_HAIR_START = 40100;
    public static final int ITEM_ID_HIGH_IDENTIFY_SCROLL = 40022;
    public static final int ITEM_ID_HIGH_IDENTIFY_SCROLL_BIND = 40023;
    public static final int ITEM_ID_IDENTIFY_SCROLL = 40000;
    public static final int ITEM_ID_IDENTIFY_SCROLL_BIND = 40001;
    public static final int ITEM_ID_IRON = 1002;
    public static final int ITEM_ID_JOB_END = 41110;
    public static final int ITEM_ID_JOB_START = 41100;
    public static final int ITEM_ID_NEW = 41104;
    public static final int ITEM_ID_PET = 24;
    public static final int ITEM_ID_PET_ADD_SKILL = 40020;
    public static final int ITEM_ID_PET_AGE = 40005;
    public static final int ITEM_ID_PET_EXPERIENCE_BOOK = 40047;
    public static final int ITEM_ID_PET_EXPERIENCE_BOOK2 = 40043;
    public static final int ITEM_ID_PET_EXPERIENCE_BOOK3 = 40006;
    public static final int ITEM_ID_PET_RESET = 40004;
    public static final int ITEM_ID_PET_RESET2 = 40015;
    public static final int ITEM_ID_PROSPERITY_DEGREE_POINT_ADD = 42003;
    public static final int ITEM_ID_RANGER = 41100;
    public static final int ITEM_ID_REPAIR = 40008;
    public static final int ITEM_ID_SKILL_PET = 42005;
    public static final int ITEM_ID_SKILL_PET_2 = 42007;
    public static final int ITEM_ID_SKILL_PET_3 = 42018;
    public static final int ITEM_ID_SKILL_PLAYER = 42004;
    public static final int ITEM_ID_SKILL_PLAYER_2 = 42006;
    public static final int ITEM_ID_SKILL_PLAYER_3 = 42017;
    public static final int ITEM_ID_SPEAK = 40017;
    public static final int ITEM_ID_SPEAK2 = 42016;
    public static final int ITEM_ID_SP_POINT_ADD = 42002;
    public static final int ITEM_ID_STAR_SCROLL = 40021;
    public static final int ITEM_ID_STONE = 1001;
    public static final int ITEM_ID_UPGRADE_IDENTIFY_SCROLL = 40024;
    public static final int ITEM_ID_UPGRADE_INTENSIFY_SCROLL = 40026;
    public static final int ITEM_ID_UPGRAND_IDENTIFY_SCROLL_BIND = 40025;
    public static final int ITEM_ID_UPGRAND_INTENSIFY_SCROLL_BIND = 40027;
    public static final int ITEM_ID_WARRIOR = 41102;
    public static final int ITEM_ID_WIZARD = 41103;
    public static final int ITEM_ID_WOOD = 1000;
    public static final int ITEM_ID_XIUZHEN = 41101;
    public static final byte ITEM_TYPE_ANYTIME_USE = 27;
    public static final byte ITEM_TYPE_ARMOR_AMULET = 10;
    public static final byte ITEM_TYPE_ARMOR_BACK = 5;
    public static final byte ITEM_TYPE_ARMOR_CLOTHES = 1;
    public static final byte ITEM_TYPE_ARMOR_FASHION = 12;
    public static final byte ITEM_TYPE_ARMOR_HAND = 7;
    public static final byte ITEM_TYPE_ARMOR_HEAD = 0;
    public static final byte ITEM_TYPE_ARMOR_NECKLACE = 8;
    public static final byte ITEM_TYPE_ARMOR_RING = 9;
    public static final byte ITEM_TYPE_ARMOR_SHOES = 6;
    public static final byte ITEM_TYPE_ARMOR_SHOULDER = 3;
    public static final byte ITEM_TYPE_ARMOR_TRANSPORT = 11;
    public static final byte ITEM_TYPE_ARMOR_TROUSERS = 2;
    public static final byte ITEM_TYPE_ARMOR_WAIST = 4;
    public static final byte ITEM_TYPE_BATTLE_USE = 26;
    public static final byte ITEM_TYPE_BUILD_MATERIAL = 29;
    public static final byte ITEM_TYPE_GEM = 30;
    public static final byte ITEM_TYPE_NOT_BATTLE_USE = 28;
    public static final byte ITEM_TYPE_OTHER = 40;
    public static final byte ITEM_TYPE_PET = 32;
    public static final byte ITEM_TYPE_SKILL_BOOK = 31;
    public static final byte ITEM_TYPE_SPECEAIL = 33;
    public static final byte ITEM_TYPE_TASK = 25;
    public static final byte ITEM_TYPE_WEAPON_BALL = 34;
    public static final byte ITEM_TYPE_WEAPON_ONEHAND_BLADE = 15;
    public static final byte ITEM_TYPE_WEAPON_ONEHAND_CROSSBOW = 21;
    public static final byte ITEM_TYPE_WEAPON_ONEHAND_GUN = 35;
    public static final byte ITEM_TYPE_WEAPON_ONEHAND_HAMMER = 37;
    public static final byte ITEM_TYPE_WEAPON_ONEHAND_HAND = 24;
    public static final byte ITEM_TYPE_WEAPON_ONEHAND_HEAVY = 17;
    public static final byte ITEM_TYPE_WEAPON_ONEHAND_SWORD = 13;
    public static final byte ITEM_TYPE_WEAPON_TWOHAND_BLADE = 16;
    public static final byte ITEM_TYPE_WEAPON_TWOHAND_BOW = 23;
    public static final byte ITEM_TYPE_WEAPON_TWOHAND_CROSSBOW = 22;
    public static final byte ITEM_TYPE_WEAPON_TWOHAND_FAN = 39;
    public static final byte ITEM_TYPE_WEAPON_TWOHAND_GUN = 36;
    public static final byte ITEM_TYPE_WEAPON_TWOHAND_HAMMER = 38;
    public static final byte ITEM_TYPE_WEAPON_TWOHAND_HEAVY = 18;
    public static final byte ITEM_TYPE_WEAPON_TWOHAND_LANCE = 20;
    public static final byte ITEM_TYPE_WEAPON_TWOHAND_STAFF = 19;
    public static final byte ITEM_TYPE_WEAPON_TWOHAND_SWORD = 14;
    public static final byte JOB_BACKUP2 = 6;
    public static final byte JOB_BACKUP3 = 10;
    public static final byte JOB_CHUISHI = 11;
    public static final byte JOB_LANWU = 12;
    public static final byte JOB_NEW = 5;
    public static final byte JOB_PET_AGI = 9;
    public static final byte JOB_PET_STR = 8;
    public static final byte JOB_PET_WIL = 7;
    public static final byte JOB_RANGER = 1;
    public static final byte JOB_WARRIOR = 3;
    public static final byte JOB_WIZARD = 4;
    public static final byte JOB_XIUZHEN = 2;
    public static final int JUMP_MAP_DATA_FLAG = 64;
    public static final int LANG_DEFAULT = 5;
    public static final int LANG_EN = 2;
    public static final int LANG_IND = 4;
    public static final int LANG_JPN = 3;
    public static final int LANG_YN = 5;
    public static final int LANG_ZHCN = 0;
    public static final int LANG_ZHHK = 1;
    public static final int LOGIN_DATA_FLAG = 22085694;
    public static final int LUCKMONEY_RKL_TYPE1 = 1;
    public static final int LUCKMONEY_RKL_TYPE10 = 10;
    public static final int LUCKMONEY_RKL_TYPE2 = 2;
    public static final int LUCKMONEY_RKL_TYPE3 = 3;
    public static final int LUCKMONEY_RKL_TYPE4 = 4;
    public static final int LUCKMONEY_RKL_TYPE5 = 5;
    public static final int LUCKMONEY_RKL_TYPE6 = 6;
    public static final int LUCKMONEY_RKL_TYPE7 = 7;
    public static final int LUCKMONEY_RKL_TYPE8 = 8;
    public static final int LUCKMONEY_RKL_TYPE9 = 9;
    public static final int LUCKMONEY_TYPE_PJF = 3;
    public static final int LUCKMONEY_TYPE_PYQ = 1;
    public static final int LUCKMONEY_TYPE_RKL = 2;
    public static final short MAIL_TITLE_ACTOR = 6;
    public static final short MAIL_TITLE_ADVICE = 10;
    public static final short MAIL_TITLE_BUG = 8;
    public static final short MAIL_TITLE_CONSUME = 2;
    public static final short MAIL_TITLE_CONSUME_ERROR = 1;
    public static final short MAIL_TITLE_ITEM = 5;
    public static final short MAIL_TITLE_NETWORD = 9;
    public static final short MAIL_TITLE_OTHER = 0;
    public static final short MAIL_TITLE_PASSNAME = 3;
    public static final short MAIL_TITLE_PASSWORD = 4;
    public static final short MAIL_TITLE_REPORT = 7;
    public static final int MAP_ID_COUNTRY_WAR = 998;
    public static final int MAP_ID_END_CITY_ALLOCATE = 19999;
    public static final int MAP_ID_END_CITY_EAST = 2999;
    public static final int MAP_ID_END_CITY_WEST = 4999;
    public static final int MAP_ID_END_COMMON = 999;
    public static final int MAP_ID_END_COUNTRY_ALLOCATE = 29999;
    public static final int MAP_ID_END_COUNTRY_EAST = 5499;
    public static final int MAP_ID_END_COUNTRY_WEST = 5999;
    public static final int MAP_ID_END_MIRROR = 6099;
    public static final int MAP_ID_END_MIRROR_ALLOCATE = 31999;
    public static final int MAP_ID_ESCORT = 999;
    public static final int MAP_ID_START_CITY_ALLOCATE = 10000;
    public static final int MAP_ID_START_CITY_EAST = 1000;
    public static final int MAP_ID_START_CITY_WEST = 3000;
    public static final int MAP_ID_START_COMMON = 1;
    public static final int MAP_ID_START_COUNTRY_ALLOCATE = 20000;
    public static final int MAP_ID_START_COUNTRY_EAST = 5000;
    public static final int MAP_ID_START_COUNTRY_WEST = 5500;
    public static final int MAP_ID_START_MIRROR = 6000;
    public static final int MAP_ID_START_MIRROR_ALLOCATE = 30000;
    public static final int MASTER_FLAG_MASTER = 1;
    public static final int MASTER_FLAG_NONE = 0;
    public static final int MASTER_FLAG_PRENTICE = 2;
    public static final short MERCENARY_FIGHT_TYPE_BLESS = 1;
    public static final short MERCENARY_FIGHT_TYPE_CURSE = 3;
    public static final short MERCENARY_FIGHT_TYPE_DEF = 2;
    public static final short MERCENARY_FIGHT_TYPE_STR = 0;
    public static final byte MONSTER_BOSS = 2;
    public static final byte MONSTER_ELITE = 1;
    public static final byte MONSTER_HIGHER_BOSS = 3;
    public static final byte MONSTER_HIGHEST_BOSS = 4;
    public static final byte MONSTER_NORMAL = 0;
    public static final byte NEAR_ALL = 0;
    public static final byte NEAR_ENCHANT_SHOP = 2;
    public static final byte NEAR_FIGHT = 4;
    public static final byte NEAR_MY_TEAM = 7;
    public static final byte NEAR_NULL = 6;
    public static final byte NEAR_PHOTO = 5;
    public static final byte NEAR_SHOP = 1;
    public static final byte NEAR_TEAM = 3;
    public static final int NEW_SCENE_DATA_FLAG = 15360;
    public static final short OFFLINE_MISSION_LIST = 10006;
    private static final int PLAYER_DATA_FLAG = 22020158;
    public static final byte PLAYER_EVENT_ACTIVITY_LIST = 102;
    public static final byte PLAYER_EVENT_CHOOSE_NO = 2;
    public static final byte PLAYER_EVENT_CHOOSE_YES = 1;
    public static final byte PLAYER_EVENT_ESCORT = 5;
    public static final byte PLAYER_EVENT_JOINCOUNTRYASK = 4;
    public static final byte PLAYER_EVENT_JOINCOUNTRYHANDLE = 7;
    public static final byte PLAYER_EVENT_MAIL = 100;
    public static final byte PLAYER_EVENT_MASTER = 6;
    public static final byte PLAYER_EVENT_MERRY = 8;
    public static final byte PLAYER_EVENT_PKASK = 3;
    public static final byte PLAYER_EVENT_TEAM_APPLY = 2;
    public static final byte PLAYER_EVENT_TEAM_INVITE = 1;
    public static final byte PLAYER_EVENT_TOURIST_MODIFY = 101;
    public static final byte PLAYER_SHOP_TYPE_ENCHANT = 1;
    public static final byte PLAYER_SHOP_TYPE_NORMAL = 0;
    public static final byte PLAYER_WEDDING_CARD = 9;
    public static final short POWER_ADD_EXP = 119;
    public static final short POWER_ADD_ITEM = 304;
    public static final short POWER_ADD_MOENY1 = 301;
    public static final short POWER_ADD_MOENY2 = 302;
    public static final short POWER_ADD_MOENY3 = 303;
    public static final short POWER_AGI = 5;
    public static final short POWER_AGI_PERCENT = 6;
    public static final short POWER_ALL_ATK_TIME = 130;
    public static final short POWER_ALL_PERCENT = 141;
    public static final short POWER_ATK_AGI = 59;
    public static final short POWER_ATK_AGI_PERCENT = 29;
    public static final short POWER_ATK_MAGIC = 60;
    public static final short POWER_ATK_MAGIC_PERCENT = 30;
    public static final short POWER_ATK_STR = 58;
    public static final short POWER_ATK_STR_PERCENT = 28;
    public static final short POWER_BACK = 71;
    public static final short POWER_BACK_PERCENT = 41;
    public static final short POWER_BALL_ATK_TIME = 174;
    public static final short POWER_BALL_PERCENT = 175;
    public static final short POWER_BLADE_ATK_TIME = 123;
    public static final short POWER_BLADE_PERCENT = 134;
    public static final short POWER_BLOCK = 67;
    public static final short POWER_BLOCK_PERCENT = 37;
    public static final short POWER_BOW_ATK_TIME = 128;
    public static final short POWER_BOW_PERCENT = 139;
    public static final short POWER_CHEST_KEY_LEVEL = 108;
    public static final short POWER_CHEST_LV1 = 100;
    public static final short POWER_CHEST_LV2 = 101;
    public static final short POWER_CHEST_LV3 = 102;
    public static final short POWER_CHEST_LV4 = 183;
    public static final short POWER_COLOR_BOX = 184;
    public static final short POWER_COMPOSITE = 131;
    public static final short POWER_CON = 3;
    public static final short POWER_CON_PERCENT = 4;
    public static final short POWER_COSTUME = 110;
    public static final short POWER_CRITICAL = 57;
    public static final short POWER_CRITICAL_PERCENT = 27;
    public static final short POWER_DEF_AGI = 62;
    public static final short POWER_DEF_AGI_PERCENT = 32;
    public static final short POWER_DEF_FIELD = 70;
    public static final short POWER_DEF_FIELD_PERCENT = 40;
    public static final short POWER_DEF_MAGIC = 63;
    public static final short POWER_DEF_MAGIC_PERCENT = 33;
    public static final short POWER_DEF_STR = 61;
    public static final short POWER_DEF_STR_PERCENT = 31;
    public static final short POWER_DODGE = 55;
    public static final short POWER_DODGE_PERCENT = 25;
    public static final short POWER_ENCHANT_ITEM = 181;
    public static final short POWER_EQUIP_ARMOR_DUR_PERCENT = 142;
    public static final short POWER_EXPIRE_TIME = 106;
    public static final short POWER_EXP_BY_TIME = 120;
    public static final short POWER_EXP_MISSION_BY_TIME = 167;
    public static final short POWER_FAN_ATK_TIME = 194;
    public static final short POWER_FAN_PERCENT = 195;
    public static final short POWER_FORMATION_BOOK = 182;
    public static final short POWER_GRARD_MASTER_AGI_ATTACK = 158;
    public static final short POWER_GRARD_MASTER_ALL_ATTACK = 161;
    public static final short POWER_GRARD_MASTER_CURSE_ATTACK = 160;
    public static final short POWER_GRARD_MASTER_MAGIC_ATTACK = 159;
    public static final short POWER_GRARD_MASTER_STR_ATTACK = 157;
    public static final short POWER_GUARD_AGI_ATTACK = 114;
    public static final short POWER_GUARD_ALL_ATTACK = 117;
    public static final short POWER_GUARD_CURSE_ATTACK = 116;
    public static final short POWER_GUARD_MAGIC_ATTACK = 115;
    public static final short POWER_GUARD_STR_ATTACK = 113;
    public static final short POWER_GUN_ATK_TIME = 190;
    public static final short POWER_GUN_PERCENT = 191;
    public static final short POWER_HAMMER_ATK_TIME = 192;
    public static final short POWER_HAMMER_PERCENT = 193;
    public static final short POWER_HAND_ATK_TIME = 127;
    public static final short POWER_HAND_ITEM_ATK_TIME = 129;
    public static final short POWER_HAND_ITEM_PERCENT = 140;
    public static final short POWER_HAND_PERCENT = 138;
    public static final short POWER_HEAL_RECOVERY = 77;
    public static final short POWER_HEAL_RECOVERY_PERCENT = 47;
    public static final short POWER_HEAVY_ATK_TIME = 124;
    public static final short POWER_HEAVY_PERCENT = 135;
    public static final short POWER_HITRATE = 54;
    public static final short POWER_HITRATE_PERCENT = 24;
    public static final short POWER_HIT_FORCE = 76;
    public static final short POWER_HIT_FORCE_PERCENT = 46;
    public static final short POWER_HP = 49;
    public static final short POWER_HPMAX = 11;
    public static final short POWER_HPMAX_PERCENT = 12;
    public static final short POWER_HPMP_RECOVER = 98;
    public static final short POWER_HP_PERCENT = 50;
    public static final short POWER_IDENTIFY = 121;
    public static final short POWER_IGNORE_BACK = 168;
    public static final short POWER_IGNORE_BLOCK = 170;
    public static final short POWER_IGNORE_INSIGHT = 171;
    public static final short POWER_IGNORE_MAGIC_BACK = 169;
    public static final short POWER_IGNORE_TOUCH = 173;
    public static final short POWER_IGNORE_WIL = 172;
    public static final short POWER_ILT = 7;
    public static final short POWER_ILT_PERCENT = 8;
    public static final short POWER_INSIGHT = 68;
    public static final short POWER_INSIGHT_PERCENT = 38;
    public static final short POWER_KEEPOUT_ATK_TIME = 178;
    public static final short POWER_LANCE_ATK_TIME = 125;
    public static final short POWER_LANCE_PERCENT = 136;
    public static final short POWER_LIFE_ABSORPTION = 73;
    public static final short POWER_LIFE_ABSORPTION_PERCENT = 43;
    public static final short POWER_MAGIC_BACK = 72;
    public static final short POWER_MAGIC_BACK_PERCENT = 42;
    public static final short POWER_MAGIC_HITRATE = 56;
    public static final short POWER_MAGIC_HITRATE_PERCENT = 26;
    public static final short POWER_MAGIC_PENETRATION = 75;
    public static final short POWER_MAGIC_PENETRATION_PERCENT = 45;
    public static final short POWER_MAGIC_PERCENT = 196;
    public static final short POWER_MANA_ABSORPTION = 74;
    public static final short POWER_MANA_ABSORPTION_PERCENT = 44;
    public static final short POWER_MANA_RECOVERY = 78;
    public static final short POWER_MANA_RECOVERY_PERCENT = 48;
    public static final short POWER_MP = 51;
    public static final short POWER_MPMAX = 13;
    public static final short POWER_MPMAX_PERCENT = 14;
    public static final short POWER_MP_PERCENT = 52;
    public static final short POWER_NEW_GET_ITEM = 180;
    public static final short POWER_NEW_GET_PET = 179;
    public static final byte POWER_NONE = 0;
    public static final short POWER_OPEN_STORE = 99;
    public static final short POWER_PENETRATION = 69;
    public static final short POWER_PENETRATION_PERCENT = 39;
    public static final short POWER_PET_ADD_EXP = 118;
    public static final short POWER_PET_AGI_PERCENT = 94;
    public static final short POWER_PET_CON_PERCENT = 93;
    public static final short POWER_PET_DAMAGE = 89;
    public static final short POWER_PET_EGG = 109;
    public static final short POWER_PET_GRARD_AGI_ATTACK = 163;
    public static final short POWER_PET_GRARD_ALL_ATTACK = 166;
    public static final short POWER_PET_GRARD_CURSE_ATTACK = 165;
    public static final short POWER_PET_GRARD_MAGIC_ATTACK = 164;
    public static final short POWER_PET_GRARD_STR_ATTACK = 162;
    public static final short POWER_PET_HPMAX_PERCENT = 90;
    public static final short POWER_PET_ILT_PERCENT = 95;
    public static final short POWER_PET_MPMAX_PERCENT = 91;
    public static final short POWER_PET_STR_PERCENT = 92;
    public static final short POWER_PET_WIS_PERCENT = 96;
    public static final short POWER_PHYSICS_PERCENT = 197;
    public static final short POWER_POWER_TITLE = 112;
    public static final short POWER_RECOVER = 80;
    public static final short POWER_RECOVER_PERCENT = 97;
    public static final short POWER_REFLECTION = 66;
    public static final short POWER_REFLECTION_PERCENT = 36;
    public static final short POWER_REMOVE_STATUS = 79;
    public static final short POWER_REQ_SLOT = 103;
    public static final short POWER_RESET_MISSION = 107;
    public static final short POWER_SELF_CRITICAL = 84;
    public static final short POWER_SKILL_BOOK_PET = 186;
    public static final short POWER_SKILL_BRK_ARMOR = 87;
    public static final short POWER_SKILL_DAMAGE = 81;
    public static final short POWER_SKILL_HITRATE = 82;
    public static final short POWER_SKILL_HIT_FORCE = 85;
    public static final short POWER_SKILL_HP = 145;
    public static final short POWER_SKILL_HP_PERCENT = 146;
    public static final short POWER_SKILL_LIFE_ABSORPTION = 149;
    public static final short POWER_SKILL_MAGIC_PENETRATION = 86;
    public static final short POWER_SKILL_MANA_ABSORPTION = 150;
    public static final short POWER_SKILL_MP = 147;
    public static final short POWER_SKILL_MP_PERCENT = 148;
    public static final short POWER_SKILL_REMOVE_STATUS = 88;
    public static final short POWER_SKILL_SCROLL = 176;
    public static final short POWER_SKILL_SCROLL_PET = 177;
    public static final short POWER_SKILL_TARGET_BACK = 151;
    public static final short POWER_SKILL_TARGET_BLOCK = 153;
    public static final short POWER_SKILL_TARGET_INSIGHT = 154;
    public static final short POWER_SKILL_TARGET_MAGIC_BACK = 152;
    public static final short POWER_SKILL_TARGET_TOUCH = 156;
    public static final short POWER_SKILL_TARGET_WIL = 155;
    public static final short POWER_SPEED = 53;
    public static final short POWER_SPEED_PERCENT = 23;
    public static final short POWER_STAFF_ATK_TIME = 126;
    public static final short POWER_STAFF_PERCENT = 137;
    public static final short POWER_STR = 1;
    public static final short POWER_STR_PERCENT = 2;
    public static final short POWER_SWORD_ATK_TIME = 122;
    public static final short POWER_SWORD_PERCENT = 133;
    public static final short POWER_TOUGH = 65;
    public static final short POWER_TOUGH_PERCENT = 35;
    public static final short POWER_TO_GXGY = 105;
    public static final short POWER_TO_WORLDMAP = 104;
    public static final short POWER_TRANSPORT = 111;
    public static final short POWER_TURN_MONSTER_CARD = 185;
    public static final short POWER_WIL = 64;
    public static final short POWER_WIL_PERCENT = 34;
    public static final short POWER_WIS = 9;
    public static final short POWER_WIS_PERCENT = 10;
    public static final byte PURCHASE_ITEM_TYPE_GEM = 1;
    public static final byte PURCHASE_ITEM_TYPE_MATERIAL = 2;
    public static final byte PURCHASE_ITEM_TYPE_OTHER = 4;
    public static final byte PURCHASE_ITEM_TYPE_TASKITEM = 3;
    public static final byte RACE_EAST = 0;
    public static final byte RACE_MAX = 2;
    public static final byte RACE_WEAT = 1;
    public static final byte RANK_COMTE = 10;
    public static final byte RANK_KING = 1;
    public static final byte RANK_KNIGHT = 4;
    public static final byte RANK_LORD = 5;
    public static final byte RANK_MARSHAL = 3;
    public static final byte RANK_NATIONAL = 7;
    public static final byte RANK_NOBLE = 6;
    public static final byte RANK_NONE = 0;
    public static final byte RANK_NO_RANK = 100;
    public static final byte RANK_PRIME = 2;
    public static final byte RANK_SOLDIER = 8;
    public static final byte RANK_SUCCOR = 9;
    public static final byte RANK_VICOMTE = 11;
    public static final int REFRESH_DATA_FLAG = 22020222;
    public static final byte RELATION_BLACK = 1;
    public static final byte RELATION_BLACK_FRIEND = 2;
    public static final byte RELATION_CLOSEFRIEND = 7;
    public static final byte RELATION_FRIEND = 0;
    public static final byte RELATION_MASTER = 3;
    public static final byte RELATION_PRENTICE = 4;
    public static final byte RELATION_TUTOR = 8;
    public static final byte SEARCH_ITEM_TYPE_ARMOR = 7;
    public static final byte SEARCH_ITEM_TYPE_BALL = 13;
    public static final byte SEARCH_ITEM_TYPE_BLADE = 2;
    public static final byte SEARCH_ITEM_TYPE_BOW = 4;
    public static final byte SEARCH_ITEM_TYPE_FAN = 17;
    public static final byte SEARCH_ITEM_TYPE_GEM = 10;
    public static final byte SEARCH_ITEM_TYPE_GUN = 14;
    public static final byte SEARCH_ITEM_TYPE_HAEAVY = 5;
    public static final byte SEARCH_ITEM_TYPE_HAMMER = 16;
    public static final byte SEARCH_ITEM_TYPE_JEWELRY = 8;
    public static final byte SEARCH_ITEM_TYPE_MATERIAL = 11;
    public static final byte SEARCH_ITEM_TYPE_OTHER = 12;
    public static final byte SEARCH_ITEM_TYPE_PET = 9;
    public static final byte SEARCH_ITEM_TYPE_PIKE = 15;
    public static final byte SEARCH_ITEM_TYPE_SPECIAL = 6;
    public static final byte SEARCH_ITEM_TYPE_STICK = 3;
    public static final byte SEARCH_ITEM_TYPE_SWORD = 1;
    public static final byte SEARCH_LEVEL_10_20 = 2;
    public static final byte SEARCH_LEVEL_1_10 = 1;
    public static final byte SEARCH_LEVEL_20_30 = 3;
    public static final byte SEARCH_LEVEL_30_40 = 4;
    public static final byte SEARCH_LEVEL_40_50 = 5;
    public static final byte SEARCH_LEVEL_50_60 = 6;
    public static final byte SEARCH_LEVEL_60_70 = 7;
    public static final byte SEARCH_LEVEL_70_80 = 8;
    public static final byte SEARCH_LEVEL_80_90 = 9;
    public static final byte SEARCH_LEVEL_ALL = 0;
    public static final byte SEARCH_MEM_ALL = 0;
    public static final byte SEARCH_MEM_APPLY = 3;
    public static final byte SEARCH_MEM_ONLINE = 1;
    public static final byte SEARCH_MEM_UN_ONLINE = 2;
    public static final byte SEARCH_SORT_OBJ_CREATETIME = 2;
    public static final byte SEARCH_SORT_OBJ_PRICE = 1;
    public static final byte SEARCH_SORT_TYPE_ASC = 1;
    public static final byte SEARCH_SORT_TYPE_DESC = -1;
    public static final int SETTING_CHAT_COUNTRY_OFF = 32;
    public static final int SETTING_CHAT_MAP_OFF = 16;
    public static final int SETTING_CHAT_PRIVATE_OFF = 128;
    public static final int SETTING_CHAT_SERVER_OFF = Integer.MIN_VALUE;
    public static final int SETTING_CHAT_TEAM_OFF = 64;
    public static final int SETTING_CHAT_UNION_OFF = 65536;
    public static final int SETTING_CHAT_WORLD_OFF = 8;
    public static final int SETTING_GAME_ACCELERATE = 134217728;
    public static final int SETTING_GLOBAL_END = 30;
    public static final int SETTING_GLOBAL_START = 18;
    public static final int SETTING_INVITE_REJECT = 1;
    public static final int SETTING_JOIN_ACCEPT = 2;
    public static final int SETTING_JOIN_REJECT = 4;
    public static final int SETTING_MAP_IMG_MINI = 33554432;
    public static final int SETTING_MAP_IMG_OFF = 67108864;
    public static final int SETTING_MAP_PLAYER_LOAD_20 = 1073741824;
    public static final int SETTING_MAP_PLAYER_LOAD_50 = 536870912;
    public static final int SETTING_MASTER_REJECT = 16384;
    public static final int SETTING_MINI_MAP_ALL = 262144;
    public static final int SETTING_MINI_MAP_OFF = 524288;
    public static final int SETTING_PET_PLAN_OFF = 1024;
    public static final int SETTING_PLAYER_MINI = 268435456;
    public static final int SETTING_SHOW_CHAT_ALL = 2048;
    public static final int SETTING_SHOW_CHAT_MORE = 4096;
    public static final int SETTING_SHOW_CHAT_OFF = 8192;
    public static final int SETTING_SHOW_NAME_ALL = 1048576;
    public static final int SETTING_SHOW_NAME_OFF = 2097152;
    public static final int SETTING_SHOW_PET_OFF = 512;
    public static final int SETTING_SHOW_PLAYER_ALL = 4194304;
    public static final int SETTING_SHOW_PLAYER_FAR = 8388608;
    public static final int SETTING_SHOW_PLAYER_OFF = 16777216;
    public static final int SETTING_SHOW_TRANSPORT_OFF = 256;
    public static final int SETTING_SPRITE_GUIDE = 32768;
    public static final byte SEX_FEMALE = 1;
    public static final byte SEX_MALE = 0;
    public static final byte SEX_MAX = 2;
    private static final short SHOP_ADVANCED_END = 23499;
    private static final short SHOP_ADVANCED_START = 23400;
    public static final short SHOP_ARENA_SINGLE = 10033;
    public static final short SHOP_ARENA_TEAM = 10034;
    public static final short SHOP_BACKUP_END = 10040;
    public static final short SHOP_BACKUP_START = 10039;
    public static final short SHOP_CAMP = 10014;
    public static final short SHOP_COMPOSE_COUNTRY_START = 10500;
    public static final short SHOP_COMPOSE_END = 10900;
    public static final short SHOP_COMPOSE_START = 10050;
    private static final short SHOP_COUNTRY_END = 23999;
    public static final short SHOP_COUNTRY_MENU = 10002;
    public static final short SHOP_COUNTRY_MISSION = 10003;
    private static final short SHOP_COUNTRY_START = 22000;
    public static final short SHOP_COUNTRY_STORE = 10009;
    public static final short SHOP_COUNTRY_SYSTEM_STORE = 10010;
    public static final short SHOP_COUNTRY_VIPGETMONEY = 10039;
    public static final short SHOP_COUNTRY_WAR = 10011;
    public static final short SHOP_DISCOUNT_END = 24200;
    public static final short SHOP_DISCOUNT_START = 24000;
    public static final short SHOP_DIVORCE = 10018;
    public static final short SHOP_ENCHANT_COUNTRY_START = 23200;
    public static final short SHOP_ENCHANT_END = 23299;
    public static final short SHOP_ENCHANT_START = 23100;
    public static final short SHOP_ESCORT_LIST = 10005;
    public static final short SHOP_EXCHANGE_END = 30200;
    public static final short SHOP_EXCHANGE_START = 30000;
    public static final short SHOP_INTEGRAL_END = 10050;
    public static final short SHOP_INTEGRAL_START = 10040;
    public static final short SHOP_MARKETPLACE = 4;
    public static final short SHOP_MARRY = 10017;
    public static final short SHOP_MARRYWISH = 12000;
    public static final short SHOP_MINIGAME_END = 23699;
    public static final short SHOP_MINIGAME_START = 23600;
    public static final short SHOP_PET_COUNTRY_START = 10950;
    public static final short SHOP_PET_END = 11000;
    public static final short SHOP_PET_START = 10911;
    public static final short SHOP_PET_USEITEM_ID = 3;
    public static final short SHOP_PLAYER_BUY = 10032;
    public static final short SHOP_PLAYER_SELL = 10031;
    public static final short SHOP_QUESTION = 10035;
    public static final short SHOP_QUESTION_SUPER_QQ = 10038;
    public static final short SHOP_QUESTION_VIP = 10036;
    public static final short SHOP_REBORN_MAP = 10004;
    public static final short SHOP_REPAIR_ID = 10001;
    public static final short SHOP_REWARD_CODE = 10007;
    public static final short SHOP_SKY_END = 10910;
    public static final short SHOP_SKY_START = 10901;
    private static final short SHOP_SOLDIER_COUNTRY_START = 21000;
    private static final short SHOP_SOLDIER_END = 21999;
    private static final short SHOP_SOLDIER_START = 20001;
    public static final short SHOP_SPORT_END = 10030;
    public static final short SHOP_SPORT_START = 10020;
    public static final short SHOP_STERIOUS = 50;
    public static final short SHOP_STORE = 10008;
    public static final short SHOP_STORE_HIGHT_VIP = 12003;
    public static final short SHOP_STORE_VIP = 10037;
    private static final short SHOP_SUPER_QQ_COUNTRY_END = 23040;
    private static final short SHOP_SUPER_QQ_COUNTRY_START = 23021;
    private static final short SHOP_SUPER_QQ_END = 2040;
    private static final short SHOP_SUPER_QQ_START = 2021;
    public static final short SHOP_TALENT = 23721;
    public static final short SHOP_TEAMBOSS = 10019;
    public static final short SHOP_UNIN = 10015;
    private static final short SHOP_VIP_COUNTRY_END = 23020;
    private static final short SHOP_VIP_COUNTRY_START = 23000;
    private static final short SHOP_VIP_END = 2020;
    private static final short SHOP_VIP_START = 2000;
    public static final short SHOP_WAR_DECLARE = 10012;
    public static final short SHOP_WAR_INFO = 10013;
    public static final short SHOP_WAR_RESULT = 10016;
    public static final int SIMPLE_FLASH_DATA_FLAG = 64;
    public static final byte SKILL_AREA_ALL = 9;
    public static final byte SKILL_AREA_ALL_NO_SELF = 37;
    public static final byte SKILL_AREA_AROUND_SIX = 8;
    public static final byte SKILL_AREA_CURSOR_1 = 1;
    public static final byte SKILL_AREA_CURSOR_2 = 2;
    public static final byte SKILL_AREA_CURSOR_3 = 3;
    public static final byte SKILL_AREA_CURSOR_4 = 4;
    public static final byte SKILL_AREA_CURSOR_5 = 5;
    public static final byte SKILL_AREA_CURSOR_6 = 6;
    public static final byte SKILL_AREA_CURSOR_ALL = -1;
    public static final byte SKILL_AREA_ENEMY_ALL = 19;
    public static final byte SKILL_AREA_ENEMY_AROUND_SIX = 18;
    public static final byte SKILL_AREA_ENEMY_FONT_BACK_TWO = 11;
    public static final byte SKILL_AREA_ENEMY_HP_LEAST = 31;
    public static final byte SKILL_AREA_ENEMY_HP_MOST = 32;
    public static final byte SKILL_AREA_ENEMY_SINGLE = 10;
    public static final byte SKILL_AREA_ENEMY_SQUARE = 17;
    public static final byte SKILL_AREA_ENEMY_TEN = 16;
    public static final byte SKILL_AREA_ENEMY_UP_DOWN_FIVE = 15;
    public static final byte SKILL_AREA_ENEMY_UP_DOWN_FOUR = 14;
    public static final byte SKILL_AREA_ENEMY_UP_DOWN_THREE = 13;
    public static final byte SKILL_AREA_ENEMY_UP_DOWN_TWO = 12;
    public static final byte SKILL_AREA_FRONT_BACK_TWO = 1;
    public static final byte SKILL_AREA_ME_ALL = 29;
    public static final byte SKILL_AREA_ME_ALL_NO_SELF = 36;
    public static final byte SKILL_AREA_ME_AROUND_SIX = 28;
    public static final byte SKILL_AREA_ME_FONT_BACK_TWO = 21;
    public static final byte SKILL_AREA_ME_HP_LEAST = 33;
    public static final byte SKILL_AREA_ME_HP_MOST = 34;
    public static final byte SKILL_AREA_ME_SIGHLE = 20;
    public static final byte SKILL_AREA_ME_SQUARE = 27;
    public static final byte SKILL_AREA_ME_TEN = 26;
    public static final byte SKILL_AREA_ME_UP_DOWN_FIVE = 25;
    public static final byte SKILL_AREA_ME_UP_DOWN_FOUR = 24;
    public static final byte SKILL_AREA_ME_UP_DOWN_THREE = 23;
    public static final byte SKILL_AREA_ME_UP_DOWN_TWO = 22;
    public static final byte SKILL_AREA_MY_OWNER = 35;
    public static final byte SKILL_AREA_MY_SELF = 30;
    public static final byte SKILL_AREA_PLAYER_AND_PET = 38;
    public static final int SKILL_AREA_SEARCH_ALL = 0;
    public static final int SKILL_AREA_SEARCH_ENEMY = 1;
    public static final int SKILL_AREA_SEARCH_FRIEND = 2;
    public static final int SKILL_AREA_SEARCH_MY_OWNER = 4;
    public static final int SKILL_AREA_SEARCH_MY_SELF = 3;
    public static final byte SKILL_AREA_SINGLE = 0;
    public static final byte SKILL_AREA_SQUARE = 7;
    public static final byte SKILL_AREA_TEN = 6;
    public static final byte SKILL_AREA_UP_DOWN_FIVE = 5;
    public static final byte SKILL_AREA_UP_DOWN_FOUR = 4;
    public static final byte SKILL_AREA_UP_DOWN_THREE = 3;
    public static final byte SKILL_AREA_UP_DOWN_TWO = 2;
    private static final short SKILL_END_OTHER = 10000;
    private static final short SKILL_END_PET_LEARN_TALENT = 7000;
    private static final short SKILL_END_PET_NORMAL_TALENT = 6000;
    private static final short SKILL_END_PLAYER = 5000;
    public static final byte SKILL_ID_OTHER = 3;
    public static final byte SKILL_ID_PET_LEARN_TALENT = 2;
    public static final byte SKILL_ID_PET_NORMAL_TALENT = 1;
    public static final byte SKILL_ID_TYPE_PLAYER = 0;
    public static final byte SKILL_POS_CENTER = 2;
    public static final byte SKILL_POS_FRONT = 1;
    public static final byte SKILL_POS_STAND = 0;
    private static final short SKILL_SHOP_COUNTRY_END_PET = 3999;
    private static final short SKILL_SHOP_COUNTRY_END_PLAYER = 1999;
    private static final short SKILL_SHOP_COUNTRY_START_PET = 3500;
    private static final short SKILL_SHOP_COUNTRY_START_PLAYER = 1500;
    private static final short SKILL_SHOP_END_OTHER = 10000;
    private static final short SKILL_SHOP_END_PET = 4000;
    private static final short SKILL_SHOP_END_PLAYER = 2000;
    private static final short SKILL_SHOP_START_PET = 2000;
    private static final short SKILL_SHOP_START_PLAYER = 1;
    public static final byte SKILL_TYPE_ACTIVE = 3;
    public static final byte SKILL_TYPE_FORMATION = 4;
    public static final byte SKILL_TYPE_OTHER = 2;
    public static final byte SKILL_TYPE_PASSIVE = 1;
    public static final byte SKILL_TYPE_PET = 1;
    public static final byte SKILL_TYPE_PLAYER = 0;
    public static final byte SKILL_TYPE_ROUND = 2;
    public static final byte SKILL_WEAPON_BALL = 22;
    public static final byte SKILL_WEAPON_BOW = 17;
    public static final byte SKILL_WEAPON_CANE = 19;
    public static final byte SKILL_WEAPON_FAN = 29;
    public static final byte SKILL_WEAPON_GUN = 23;
    public static final byte SKILL_WEAPON_HAMMER = 26;
    public static final byte SKILL_WEAPON_HAND = 18;
    public static final byte SKILL_WEAPON_HEAVY_BLADE = 11;
    public static final byte SKILL_WEAPON_HEAVY_CROSSBOW = 16;
    public static final byte SKILL_WEAPON_HEAVY_GUN = 25;
    public static final byte SKILL_WEAPON_HEAVY_HAMMER = 28;
    public static final byte SKILL_WEAPON_HEAVY_SWORD = 8;
    public static final byte SKILL_WEAPON_LANCE = 13;
    public static final byte SKILL_WEAPON_MELEE_1 = 1;
    public static final byte SKILL_WEAPON_MELEE_2 = 2;
    public static final byte SKILL_WEAPON_MELEE_3 = 3;
    public static final byte SKILL_WEAPON_NONE = 0;
    public static final byte SKILL_WEAPON_ONE_BLADE = 9;
    public static final byte SKILL_WEAPON_ONE_CROSSBOW = 14;
    public static final byte SKILL_WEAPON_ONE_HAND = 5;
    public static final byte SKILL_WEAPON_ONE_HAND_BLADE = 21;
    public static final byte SKILL_WEAPON_ONE_HEAVY = 12;
    public static final byte SKILL_WEAPON_ONE_SWORD = 6;
    public static final byte SKILL_WEAPON_RANGE = 4;
    public static final byte SKILL_WEAPON_SWORD = 20;
    public static final byte SKILL_WEAPON_TOW_CROSSBOW = 15;
    public static final byte SKILL_WEAPON_TWO_BLADE = 10;
    public static final byte SKILL_WEAPON_TWO_GUN = 24;
    public static final byte SKILL_WEAPON_TWO_HAMMER = 27;
    public static final byte SKILL_WEAPON_TWO_SWORD = 7;
    public static final int SPRITE_USE_ITEM = 1215;
    public static final byte SUCCESS = 1;
    public static final short endChar = 122;
    public static final short startChar = 97;
    public static final String[] skillTypeText = {"", GameText.STR_PASSIVE_SKILL, GameText.STR_ROUND_SKILL_TITLE, GameText.STR_ACTIVE_SKILL, "Lãng quên"};
    public static final String[] skillWeaponText = {"Không hạn chế", "Tay không, Loại kiếm, Loại đao, Vũ khí nặng, Vũ khí dài", "Kiếm nhẹ, Đao nhẹ", "Kiếm nặng, Đao nặng, Vũ khí nặng, Vũ khí dài", "Nỏ nhẹ, Nỏ nặng, Cung", "Vũ khí đơn thủ hoặc tay không", "Hạn chế kiếm đơn thủ", "Hạn chế cầm 2 kiếm đơn thủ", "Hạn chế kiếm nặng", "Hạn chế đao", "Hạn chế cầm 2 đao đơn thủ", "Hạn chế đao nặng", "Hạn chế vũ khí nặng", "Hạn chế vũ khí dài", "Nỏ nhẹ, Nỏ nặng", "Hạn chế cầm 2 nỏ nhẹ", "Hạn chế nỏ nặng", "Cung", "Tay không", "Trượng", "Hạn chế kiếm", "Hạn chế đao đơn thủ", "Hạn chế pháp khí", "Súng Nhẹ, Súng Nặng", "Súng Nhẹ", "Súng Nặng", "Khinh Chùy, Trọng Chùy", "Khinh Chùy", "Trọng Chùy", "Quạt"};
    public static final String[] skillAreaText = {"Đơn thể", "2 người trước sau", "2 người trên dưới", "3 người trên dưới", "4 người trên dưới", "5 người trên dưới", "Chữ thập", "Hình vuông", "Đường thẳng 6 người", "Toàn bộ", "1 địch", "2 địch trước sau", "2 địch trên dưới", "3 địch trên dưới", "4 địch trên dưới", "5 địch trên dưới", "Chữ thập địch", "Hình vuông địch", "Đường thẳng 6 địch", "Toàn bộ địch", "Bản thân", "2 người trước sau mình", "2 người trên dưới mình", "3 người trên dưới mình", "4 người trên dưới mình", "5 người trên dưới mình", "Chữ thập", "Hình vuông", "Đường thẳng 6 người", "Toàn bộ", "Tự thân", "Mục tiêu HP thấp nhất bên địch hiện tại", "Mục tiêu HP cao nhất bên địch hiện tại", "Mục tiêu HP thấp nhất bên ta hiện tại", "Mục tiêu HP cao nhất bên ta hiện tại", "Chủ nhân", "Toàn thể bên ta (Không gồm bản thân)", "Toàn bộ (Không gồm bản thân)", "Trân thú và chủ nhân"};
    public static final String[] skillPositionText = {"Tại chỗ", "Trước mục tiêu", "Trung tâm"};
    public static final String[] gradeText = {GameText.STR_COMMON, "Tinh chế", "Hiếm có", "Sử thi", "T.thuyết", "Thần thoại"};
    public static final byte[] gradeGoods = {-1, 0, 1, 2, 3, 4, 5};
    public static final String[] monsterAIConditionText = {"Không điều kiện", "HP nhỏ hơn %U phần trăm", "HP lớn hơn %U phần trăm", "%U phần trăm thực hiện", "Chiến trường đã thực hiện lớn hơn %U hiệp đấu", "Số lượng người chơi sống lớn hơn %U", "Số lượng quái sống lớn hơn %U"};
    public static final String[] monsterAIText = {"", "Kẻ địch thù hận ít nhất", "Kẻ địch thù hận cao nhất", "Kẻ địch HP thấp nhất", "Kẻ địch HP cao nhất", "Kẻ địch tốc độ thấp nhất", "Kẻ địch tốc độ cao nhất", "Đội hữu HP thấp nhất", "Đội hữu HP cao nhất", "Đội hữu tốc độ thấp nhất", "Đội hữu tốc độ cao nhất", "Địch ngẫu nhiên", "Đội hữu ngẫu nhiên", "Bản thân", "Đội hữu đã chết ngẫu nhiên", "Người sống (trừ bản thân) ngẫu nhiên", "Bỏ chạy"};
    public static final String[] monsterTypeText = {GameText.STR_COMMON, "Tinh anh", "BOSS", "BOSS cao cấp", "BOSS viễn cổ"};
    public static final String[] monsterGroupTypeText = {"Chiến đấu thường quy", "Chiến đấu BOSS", "Chiến đấu thường quy dẫn theo NPC", "Chiến đấu thường quy mang theo VIP"};
    public static final String[] itemTypeText = {"Đầu", "Áo", "Quần", "Vai", "Đai", "Lưng", "Hài", "Găng", "Vòng", "Nhẫn", "Bùa", GameText.STR_PAY_DESCRIBE_FOREVER_MOUNT, GameText.STR_PAY_DESCRIBE_NEWEST_FASHION, "Kiếm đơn thủ", "Kiếm song thủ", "Đao đơn thủ", "Đao song thủ", "Vũ khí nhẹ", "Vũ khí nặng", "Trượng", "Vũ khí dài", "Nỏ nhẹ", "Nỏ nặng", "Cung tiễn", "Tay phụ", "Vật phẩm nhiệm vụ", "Đạo cụ chiến đấu", "Đạo cụ thế giới", "Đạo cụ thường", "Vật liệu kiến trúc", "Bảo thạch", "Sách kĩ năng", GameText.STR_PAY_DESCRIBE_SUPERSTRONG_PET, "Đặc thù", "Pháp khí", "Súng Nhẹ", "Súng Nặng", "Khinh Chùy", "Trọng Chùy", "Quạt", "Chờ định nghĩa"};
    public static final String[] sexTEXT = {GameText.STR_CONDITION_SEX, "Nữ"};
    public static final String[] raceText = {"Đông Phương", "Tây Phương"};
    public static final String[] jobText = {"", "H.Khách", "T.Chân", "Ch.sĩ", "P.sư", "Hiền Giả", "Võ Thánh", "Duệ Trí", "Dũng Mãnh", "Tấn Tiệp", "Vua Súng", "Chùy Sư", "Lam Vũ"};
    public static final String[] jobInfoText = {"", "\t\t  Hiệp Khách coi trọng tu luyện nội công và kiếm thuật. Có năng lực sát thương chớp nhoáng.Hiệp Khách chú trọng tăng /cFFA500Nhanh Nhẹn/p, có thể giúp Hiệp Khách tăng điểm bạo kích và sát thương xuyên kích.", " Tu Chân coi trọng tu luyện tinh thần, giỏi phù thuật và các loại thuật ngũ hành, giúp đội hữu hồi phục và tăng năng lực toàn đội.Tu Chân chú trọng tăng /cFFA500Thể Lực/p và /cFFA500Cảm Trí/p, Thể Lực có thể giúp Tu Chân có điểm HP cao,Cảm Trí sẽ giúp họ có được sức kháng ma pháp mạnh.", "        Chiến Sĩ có thể đánh cận chiến, dùng sức mạnh cường đại đẩy lui địch, có thể dụng quang hoàn sức mạnh bảo vệ giúp đội hữu xóa bỏ ma pháp bất lợi.Chiến Sĩ chú trọng tăng /cFFA500Sức Mạnh/p, nó có thể giúp Chiến Sĩ có sức sát thương mạnh hơn và điểm HP cao hơn.", "       Pháp Sư có lực tinh thần mạnh, có thể tiến hành tấn công ma pháp phạm vi rộng. Pháp Sư chú trọng tăng /cFFA500Trí Lực/p, nó có thể giúp pháp sư có sức sát thương ma pháp và điểm MP cao, đồng thời năng lực kháng ma pháp càng mạnh."};
    private static final byte[][] raceJobList = {new byte[]{1, 2}, new byte[]{3, 4}};
    public static final String[] rankText = {"Không hạn chế", "Q.Vương", "Tể Tướng", GameText2.STR_BATTLE_BATTLEGROUND_RANK18, "Tướng Quân", "Lãnh Chủ", "Quý Tộc", "Bá Tánh", "Binh Sĩ", "Viện Quân", "Bá tước", "Tử tước"};
    public static final String[] buildingText = {"Bảng Quốc Lực", "Hoàng Cung", "Quân Doanh", "Nhà Dân", "Xưởng Gỗ", "Xưởng Đá", "Xưởng Sắt", "Sở Kĩ Năng Kiếm Khách", "Sở Kĩ Năng Tu Chân", "Sở Kĩ Năng Chiến Sĩ", "Sở Kĩ Năng Pháp Sư", "Tiệm Đạo Cụ", "Tiệm Vũ Khí", "Tiệm Phòng Cụ"};
    public static final String[] searchMemText = {"Sở hữu", "Online", GameText.STR_LIST_DESC_NOT_ONLINE, GameText2.STR_COST_REWARD_NEED};
    public static final String[] AtkTypeText = {"Chém gần", "Chém xa", "Đâm gần", "Đâm xa", "Ma công", "Phù chú", "Chúc phúc"};
    public static final String[] bufferText = {"Không", "Trúng Độc", "Hỏa Thiêu", "Mất Máu", "Giảm thuộc tính", "Cấm Ngôn", "Phong Kĩ", "Phong Ma", "Định Thân", "Hỗn Loạn", "Suy Yếu", "Tăng thuộc tính", "Hồi MP duy trì", "Hồi HP duy trì", "Ảo Ảnh", "Vô hiệu Ma Công", "Vô hiệu Vật Lý", "Miễn Phong Ma", "Miễn Định Thân", "Miễn Hỗn Loạn", "Miễn mọi giảm ích", "Vô Địch", "Miễn Cấm Ngôn", "Miễn Phong Kĩ", "Miễn Suy Yếu", "Tăng Ích", "Giảm Ích", "Tâm Bất Tử", "Cải Tử Hoàn Sinh", "Rối Tử Vong", "Xua đuổi", "Trào Phúng", "Miễn dịch trào phúng"};
    public static final String[] bufferInfoText = {"Không", "Trúng Độc", "Hỏa Thiêu ", "Mất Máu", "Giảm thuộc tính", "Cấm Ngôn", "Phong Kĩ", "Phong Ma", "Định Thân", "Hỗn Loạn", "Suy Yếu", "Tăng thuộc tính", "Hồi MP duy trì", "Hồi HP duy trì", "Không thể bị kĩ năng tập thể đánh trúng", "Ma Công vô hiệu", "Vật Lý vô hiệu", "Hiệu ứng Phong Ma vô hiệu", "Hiệu ứng Định Thân vô hiệu", "Hiệu ứng Hỗn Loạn vô hiệu", "Miễn mọi giảm ích", "Vô Địch", "Hiệu ứng Cấm Ngôn vô hiệu", "Hiệu ứng Phong Kĩ vô hiệu", "Hiệu ứng Suy Yếu vô hiệu", "Tăng ích", "Giảm ích", "Sau khi chết, hồi sinh và hồi phục 1 điểm HP. 1 trận chiến chỉ có tác dụng 1 lần", "Sau khi chết, hồi sinh và hồi phục toàn bộ MP, 1 trận chiến chỉ có tác dụng 1 lần", "Khi HP= 0, không chết ngay. Khi hiệp đấu kết thúc mới kích hoạt hiệu ứng chết.", "Hồi Sinh, Tâm Bất Tử, Cải Từ Hoàn Sinh không có tác dụng với trân thú này.", "Trào Phúng", "Hiệu ứng Trào Phúng không có tác dụng"};
    public static final String[] mercenaryFight = {"Mãnh công", "Trị liệu", GameText.STR_COUNTRY_UNION_STATUS_PROTECT, "Phù chú"};
    public static final String[] goodsTypeText = {"Tất cả", "Kiếm", "Súng", "Đao", "Trượng", "Cung", "Nặng", "Longipes", "Trường Thương", "PhápKhí", "Chùy", "Quạt", "Hộ giáp", "SứcPhẩm", "Pet", GameText.STR_GEM, "Vật liệu", GameText.STR_ACTOR_SELL_FIND_DF};
    public static final int[] goodsType = {0, 1, 14, 2, 3, 4, 5, 6, 15, 13, 16, 17, 7, 8, 9, 10, 11, 12};
    public static final int[] goodsIcon = {6, 43, 4, 14, 5, 8, 54, 12, 40, 56, 57, 23, 20, 25, 34, 31, 35};
    public static final String[] purchaseTypeText = {"--", GameText.STR_GEM, "Vật liệu", "Vật phẩm nhiệm vụ", GameText.STR_ACTOR_SELL_FIND_DF};
    public static final byte[] purchaseType = {-1, 1, 2, 3, 4};
    public static final int[] purchaseIcon = {34, 30, 32, 35};
    public static final String[] goodsLevelText = {"Tất cả", "Lv 1-10", "Lv 11-20", "Lv 21-30", "Lv 31-40", "Lv 41-50", "Lv 51-60", "Lv 61-70", "Lv 71-80", "Lv 81-90"};
    public static final String[] NEARSTR = {GameText.STR_MENU_SELECT, GameText.STR_TYPE_PLAYER_SHOP_NAME, "Sạp", "Tổ đội", "Chiến đấu", GameText.STR_PHOTO, "Nhàn rỗi"};
    public static final String[] ADMINSTR = {"", "Quản lý game", "Quản lý thư", "Quản lý giao dịch", "Quản lý quốc gia"};
    public static final String[] countryBooks = {"", GameText.STR_CHANGE_NAME, "Tăng phồn vinh", "Đổi tư nguyên", "Tăng số dan", GameText.STR_COUNTRY_ADD_LAND, "Tăng điểm quan lực", "Tăng quan lực (Đất tiêu hao)", "Cài lại nhiệm vụ quốc gia trong ngày", "Tăng Phồn Vinh", "Cưỡng chế tấn công"};
    public static final String[][] DONATE_MONEY3 = {new String[]{"1 vạn Đồng", "Không"}, new String[]{"10 vạn Đồng", "Không"}, new String[]{"100 vạn Đồng", "Không"}};
    public static final int[][] DONATE_MONEY3_VALUE = {new int[]{1, 10000}, new int[]{1, 100000}, new int[]{1, 1000000}};
    public static final String[][] DONATE_MONEY1 = {new String[]{"10 Vàng", "10 Độ Cống Hiến"}, new String[]{"50 Vàng", "50 Độ Cống Hiến"}, new String[]{"100 Vàng", "100 Độ Cống Hiến"}, new String[]{"500 Vàng", "500 Độ Cống Hiến"}, new String[]{"1000 Vàng", "1000 Độ Cống Hiến"}};
    public static final int[][] DONATE_MONEY1_VALUE = {new int[]{2, 10}, new int[]{2, 50}, new int[]{2, 100}, new int[]{2, 500}, new int[]{2, 1000}};
    public static final String[][] DONATE_WOOD = {new String[]{"5 Gỗ", "1 Độ Cống Hiến"}, new String[]{"50 Gỗ", "10 Độ Cống Hiến"}, new String[]{"500 Gỗ", "100 Độ Cống Hiến"}};
    public static final int[][] DONATE_WOOD_VALUE = {new int[]{3, 5}, new int[]{3, 50}, new int[]{3, 500}};
    public static final String[][] DONATE_STONE = {new String[]{"5 Đá", "1 Độ Cống Hiến"}, new String[]{"50 Đá", "10 Độ Cống Hiến"}, new String[]{"500 Đá", "100 Độ Cống Hiến"}};
    public static final int[][] DONATE_STONE_VALUE = {new int[]{4, 5}, new int[]{4, 50}, new int[]{4, 500}};
    public static final String[][] DONATE_IRON = {new String[]{"5 Sắt", "1 Độ Cống Hiến"}, new String[]{"50 Sắt", "10 Độ Cống Hiến"}, new String[]{"500 Sắt", "100 Độ Cống Hiến"}};
    public static final int[][] DONATE_IRON_VALUE = {new int[]{5, 5}, new int[]{5, 50}, new int[]{5, 500}};
    public static byte bindType = 1;

    public static byte getAnimeStartType(int i) {
        return (byte) (i & 7);
    }

    public static byte getAnimeTraceType(int i) {
        return (byte) ((i >> 3) & 7);
    }

    public static long getBufferBitValue(int i) {
        if (i == 0) {
            return 0L;
        }
        return 1 << i;
    }

    public static int getGradeColor(int i) {
        if (i == 0) {
            return 15066597;
        }
        if (i == 1) {
            return 4978754;
        }
        if (i == 2) {
            return 4369912;
        }
        if (i == 3) {
            return Utilities.COLOR_ORANGE;
        }
        if (i != 4) {
            return i != 5 ? 16777215 : 16711680;
        }
        return 12991465;
    }

    public static int getSearchTypeByArea(byte b) {
        if ((b >= 10 && b <= 19) || b == 31 || b == 32) {
            return 1;
        }
        if ((b >= 20 && b <= 29) || b == 33 || b == 34 || b == 36) {
            return 2;
        }
        if (b == 30) {
            return 3;
        }
        return b == 35 ? 4 : 0;
    }

    public static int getSkillAreaPlayerNum(byte b) {
        switch (b) {
            case 1:
            case 2:
            case 11:
            case 12:
            case 21:
            case 22:
            case 38:
                return 2;
            case 3:
            case 13:
            case 23:
                return 3;
            case 4:
            case 6:
            case 7:
            case 14:
            case 16:
            case 17:
            case 24:
            case 26:
            case 27:
                return 4;
            case 5:
            case 15:
            case 25:
                return 5;
            case 8:
            case 18:
            case 28:
                return 6;
            case 9:
            case 19:
            case 29:
            case 36:
            case 37:
                return -1;
            case 10:
            case 20:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            default:
                return 1;
        }
    }

    public static byte getTypeBySkillID(short s) {
        if (s < 5000) {
            return (byte) 0;
        }
        if (s < 6000) {
            return (byte) 1;
        }
        return s < 7000 ? (byte) 2 : (byte) 3;
    }

    public static byte getTypeBySkillShopID(int i) {
        if (i < 1 || i >= 2000) {
            return (i < 2000 || i >= 4000) ? (byte) 2 : (byte) 1;
        }
        return (byte) 0;
    }

    public static boolean isAdvancedShop(short s) {
        return s >= 23400 && s < 23499;
    }

    public static boolean isAllocateCityMap(int i) {
        return i >= 10000 && i <= 19999;
    }

    public static boolean isAllocateCountryMap(int i) {
        return i >= 20000 && i <= 29999;
    }

    public static boolean isAllocateMirrorMap(int i) {
        return i >= 30000 && i <= 31999;
    }

    public static final boolean isArenaShop(short s) {
        return s >= 10020 && s < 10030;
    }

    public static final boolean isChangeJobItem(int i) {
        return i >= 41100 && i <= 41110;
    }

    public static boolean isCityMap(int i) {
        if (i < 1000 || i > 2999) {
            return i >= 3000 && i <= 4999;
        }
        return true;
    }

    public static boolean isCommonMap(int i) {
        return i >= 1 && i <= 999;
    }

    public static final boolean isComposeShop(short s) {
        return s >= 10050 && s < 10900;
    }

    public static boolean isCountryMap(int i) {
        if (i < 5000 || i > 5499) {
            return i >= 5500 && i <= 5999;
        }
        return true;
    }

    public static boolean isCountryShop(short s) {
        return s >= 22000 && s <= 23999;
    }

    public static boolean isCountrySkillShop(short s) {
        if (s < 1500 || s > 1999) {
            return s >= 3500 && s <= 3999;
        }
        return true;
    }

    public static boolean isCountrySoldierShop(short s) {
        return s >= 21000 && s <= 21999;
    }

    public static final boolean isCountryWarMap(int i) {
        return i == 998;
    }

    public static boolean isDiscountShop(short s) {
        return s == 50 || (s >= 24000 && s <= 24200);
    }

    public static boolean isEnchantCountryShop(short s) {
        return s >= 23200 && s <= 23299;
    }

    public static boolean isEnchantShop(short s) {
        return s >= 23100 && s < 23200;
    }

    public static final boolean isEscortMap(int i) {
        return i == 999;
    }

    public static final boolean isExchangeShop(short s) {
        return s >= 30000 && s < 30200;
    }

    public static boolean isFaceItem(int i) {
        return i >= 40200 && i <= 40249;
    }

    public static final boolean isFurnaceShop(short s) {
        return s >= 11001 && s < 11040;
    }

    public static boolean isGuessGameShop(short s) {
        return s >= 23600 && s <= 23699;
    }

    public static boolean isHairItem(int i) {
        return i >= 40100 && i <= 40199;
    }

    public static boolean isHeavyTypeWeapon(int i) {
        if (i > 0) {
            return i == 14 || i == 16 || i == 18 || i == 19 || i == 20 || i == 22 || i == 23 || i == 34 || i == 36 || i == 38 || i == 39;
        }
        return false;
    }

    public static final boolean isIntegralShop(short s) {
        return s >= 10040 && s < 10050;
    }

    public static boolean isMirrorMap(int i) {
        return i >= 6000 && i <= 6099;
    }

    public static boolean isNeedLockVerify(byte b) {
        return (b == 1 || b == 2 || b == 3) ? false : true;
    }

    public static boolean isNetBattleID(int i) {
        return i >= 10000 && i <= 15000;
    }

    public static boolean isNoHeavyTypeWeapon(int i) {
        if (i > 0) {
            return i == 13 || i == 15 || i == 17 || i == 21 || i == 17 || i == 35 || i == 37;
        }
        return false;
    }

    public static boolean isNullHand(int i, int i2) {
        return i < 0 && i2 < 0;
    }

    public static boolean isPetJob(byte b) {
        return b == 7 || b == 8 || b == 9;
    }

    public static final boolean isPetShop(short s) {
        return s >= 10911 && s < 11000;
    }

    public static boolean isPhysicalAtkType(byte b) {
        return b <= 3;
    }

    public static final boolean isSkyArenaShop(short s) {
        return s >= 10901 && s < 10910;
    }

    public static boolean isSoldierShop(short s) {
        return s >= 20001 && s <= 21999;
    }

    public static boolean isSuperQQShop(short s) {
        return (s >= 23021 && s <= 23040) || (s >= 2021 && s <= 2040);
    }

    public static boolean isTalentShop(short s) {
        return s == 23721;
    }

    public static boolean isTwoHand(int i, int i2) {
        return i > 0 && i2 > 0;
    }

    public static boolean isValidBall(int i, int i2) {
        return 34 == i || 34 == i2;
    }

    public static boolean isValidBow(int i, int i2) {
        return 23 == i || 23 == i2;
    }

    public static boolean isValidLance(int i, int i2) {
        return 20 == i || 20 == i2;
    }

    public static boolean isValidOneBlade(int i, int i2) {
        return 15 == i || 15 == i2;
    }

    public static boolean isValidOneCrossrow(int i, int i2) {
        return 21 == i || 21 == i2;
    }

    public static boolean isValidOneGun(int i, int i2) {
        return 35 == i || 35 == i2;
    }

    public static boolean isValidOneHammer(int i, int i2) {
        return 37 == i || 37 == i2;
    }

    public static boolean isValidOneHeavy(int i, int i2) {
        return 17 == i || 17 == i2;
    }

    public static boolean isValidOneSword(int i, int i2) {
        return 13 == i || 13 == i2;
    }

    public static boolean isValidStaff(int i, int i2) {
        return 19 == i || 19 == i2;
    }

    public static boolean isValidTwoBlade(int i, int i2) {
        return 16 == i || 16 == i2;
    }

    public static boolean isValidTwoCrossrow(int i, int i2) {
        return 22 == i || 22 == i2;
    }

    public static boolean isValidTwoFan(int i, int i2) {
        return 39 == i || 39 == i2;
    }

    public static boolean isValidTwoGun(int i, int i2) {
        return 36 == i || 36 == i2;
    }

    public static boolean isValidTwoHammer(int i, int i2) {
        return 38 == i || 38 == i2;
    }

    public static boolean isValidTwoHeavy(int i, int i2) {
        return 18 == i || 18 == i2;
    }

    public static boolean isValidTwoSword(int i, int i2) {
        return 14 == i || 14 == i2;
    }

    public static boolean isVipShop(short s) {
        return (s >= 23000 && s <= 23020) || (s >= 2000 && s <= 2020);
    }

    public static boolean checkID(String str) {
        char cCharAt;
        try {
            return !GameWorld.isLoginSetting(1) || ((cCharAt = str.charAt(0)) >= 'a' && cCharAt <= 'z');
        } catch (Exception unused) {
        }
    }

    public static String getAreaID(int i, boolean z) {
        char c;
        int i2 = i / ID_PER_AREA;
        int i3 = i % ID_PER_AREA;
        char c2 = 'a';
        char c3 = (char) (i2 + 97);
        if (c3 > 'z') {
            c = (char) ((c3 % 'z') + 96);
        } else {
            c2 = c3;
            c = '!';
        }
        if (!z) {
            return "" + i3;
        }
        if (c != '!') {
            return "" + c2 + c + i3;
        }
        return "" + c2 + i3;
    }

    public static int getIdByAreaID(String str, int i) {
        int i2;
        if (str != null) {
            try {
                if (str.trim().equals("") || str.length() <= 0) {
                    return 0;
                }
                char cCharAt = str.charAt(0);
                char cCharAt2 = str.length() >= 2 ? str.charAt(1) : '!';
                if (cCharAt < 'a' || cCharAt > 'z') {
                    i2 = i / ID_PER_AREA;
                } else if (cCharAt2 >= 'a' && cCharAt2 <= 'z') {
                    i2 = cCharAt2 - 'G';
                    str = str.substring(2);
                } else {
                    i2 = cCharAt - 'a';
                    str = str.substring(1);
                }
                return (i2 * ID_PER_AREA) + Tool.parseInt(str, 0);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x025c  */
    /* JADX WARN: Code duplicated, block: B:248:0x0640  */
    /* JADX WARN: Code duplicated, block: B:255:0x064d  */
    /* JADX WARN: Code duplicated, block: B:262:0x065a  */
    /* JADX WARN: Code duplicated, block: B:269:0x0667  */
    /* JADX WARN: Code duplicated, block: B:274:0x0670  */
    /* JADX WARN: Code duplicated, block: B:278:0x0677  */
    /* JADX WARN: Code duplicated, block: B:282:0x067e  */
    /* JADX WARN: Code duplicated, block: B:288:0x0689  */
    /* JADX WARN: Code duplicated, block: B:294:0x0694 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:298:0x069b  */
    /* JADX WARN: Code duplicated, block: B:303:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:312:0x06b5  */
    public static void processBattlePower(Battle battle, Player player, Player player2, Skill skill, int i, short s, int i2, int i3, int i4, Vector vector) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13 = s;
        if (battle == null || player == null || i <= 0) {
            return;
        }
        int i14 = i2;
        if (i14 == 27 && player.isTabStatus(134217728)) {
            i14 = 0;
        }
        if (i14 == 28 && player.isTabStatus(268435456)) {
            i14 = 0;
        }
        int i15 = (i14 == 29 && player.isTabStatus(536870912)) ? 0 : i14;
        if (i15 != 0) {
            if (i15 != 25 && i15 != 26 && player.isBattleStatus(getBufferBitValue(21))) {
                WorldMessage.addSystemChat(getBufferString(i15) + "Vô hiệu,(" + PowerString.makeColorString(player.getName(), 65280) + ")Trạng thái vô địch!");
                return;
            }
            if (getBufferType(i15) == 26) {
                if (player.isBattleStatus(getBufferBitValue(20))) {
                    WorldMessage.addSystemChat(getBufferString(i15) + "Vô hiệu,(" + PowerString.makeColorString(player.getName(), 65280) + ")Miễn toàn bộ giảm ích!");
                    return;
                }
                if (i15 == 8 && player.isBattleStatus(getBufferBitValue(18))) {
                    WorldMessage.addSystemChat("(" + PowerString.makeColorString(player.getName(), 65280) + ")Miễn Định Thân!");
                    return;
                }
                if (i15 == 7 && player.isBattleStatus(getBufferBitValue(17))) {
                    WorldMessage.addSystemChat("(" + PowerString.makeColorString(player.getName(), 65280) + ")Miễn Phong Ma!");
                    return;
                }
                if (i15 == 31 && player.isBattleStatus(getBufferBitValue(32))) {
                    WorldMessage.addSystemChat("(" + PowerString.makeColorString(player.getName(), 65280) + ")Miễn dịch trào phúng!");
                    return;
                }
                if (i15 == 9 && player.isBattleStatus(getBufferBitValue(19))) {
                    WorldMessage.addSystemChat("(" + PowerString.makeColorString(player.getName(), 65280) + ")Miễn Hỗn Loạn!");
                    return;
                }
                if (i15 == 5 && player.isBattleStatus(getBufferBitValue(22))) {
                    WorldMessage.addSystemChat("(" + PowerString.makeColorString(player.getName(), 65280) + ")Miễn Cấm Ngôn!");
                    return;
                }
                if (i15 == 6 && player.isBattleStatus(getBufferBitValue(23))) {
                    WorldMessage.addSystemChat("(" + PowerString.makeColorString(player.getName(), 65280) + ")Miễn Phong Kĩ!");
                    return;
                }
                if (i15 == 10 && player.isBattleStatus(getBufferBitValue(24))) {
                    WorldMessage.addSystemChat("(" + PowerString.makeColorString(player.getName(), 65280) + ")Miễn Suy Yếu!");
                    return;
                }
                if (battle.isWilSuccess(player, player2, skill)) {
                    WorldMessage.addSystemChat(getBufferString(i15) + "Vô hiệu,(" + PowerString.makeColorString(player.getName(), 65280) + ")Kháng Trạng Thái!");
                    return;
                }
            }
        }
        if (i != 97) {
            int i16 = 36;
            if (i == 174) {
                i9 = 0;
                int equipWeaponType = player.getEquipWeaponType();
                if (i != 122 && equipWeaponType != 13 && equipWeaponType != 14) {
                    return;
                }
                if (i != 123 && equipWeaponType != 15 && equipWeaponType != 16) {
                    return;
                }
                if (i != 124 && equipWeaponType != 17 && equipWeaponType != 18) {
                    return;
                }
                if (i != 125 && equipWeaponType != 20) {
                    return;
                }
                if (i != 126 && equipWeaponType != 19) {
                    return;
                }
                if (i != 174 && equipWeaponType != 34) {
                    return;
                }
                if (i != 190 && equipWeaponType != 35 && equipWeaponType != 36) {
                    return;
                }
                if (i != 192 && equipWeaponType != 37 && equipWeaponType != 38) {
                    return;
                }
                if (i != 194 && equipWeaponType != 39) {
                    return;
                }
                if (i != 127 && equipWeaponType != -401) {
                    return;
                }
                if (i != 128 && equipWeaponType != 21 && equipWeaponType != 22 && equipWeaponType != 23) {
                    return;
                }
                if (i != 129 && equipWeaponType != 24) {
                    return;
                }
                i16 = 35;
                player.addValue(35, i13);
                i8 = i13;
                i6 = i16;
                i7 = i9;
            } else {
                if (i == 178) {
                    i7 = player.keepout_atk_time;
                    int i17 = (i13 >= 0 || i7 + i13 > 0 || !player.isTabStatus(1073741824)) ? i13 : i13 + 1;
                    i16 = 250;
                    player.addValue(250, i17);
                    i8 = i17;
                } else if (i == 190 || i == 192 || i == 194) {
                    i9 = 0;
                    int equipWeaponType2 = player.getEquipWeaponType();
                    if (i != 122) {
                    }
                    if (i != 123) {
                    }
                    if (i != 124) {
                    }
                    if (i != 125) {
                    }
                    if (i != 126) {
                    }
                    if (i != 174) {
                    }
                    if (i != 190) {
                    }
                    if (i != 192) {
                    }
                    if (i != 194) {
                    }
                    if (i != 127) {
                    }
                    if (i != 128) {
                    }
                    if (i != 129) {
                    }
                    i16 = 35;
                    player.addValue(35, i13);
                    i8 = i13;
                    i6 = i16;
                    i7 = i9;
                } else {
                    int i18 = 43;
                    switch (i) {
                        case 23:
                            i9 = 0;
                            int i19 = (i13 * player.get(31)) / 100;
                            player.addValue(31, i19);
                            i6 = 31;
                            i8 = i19;
                            i7 = i9;
                            break;
                        case 24:
                            i9 = 0;
                            int i20 = (player.get(43) * i13) / 100;
                            player.addValue(43, i20);
                            i8 = i20;
                            i6 = i18;
                            i7 = i9;
                            break;
                        case 25:
                            i9 = 0;
                            int i21 = (player.get(42) * i13) / 100;
                            player.addValue(42, i21);
                            i8 = i21;
                            i6 = 42;
                            i7 = i9;
                            break;
                        case 26:
                            i9 = 0;
                            i16 = 44;
                            i10 = (player.get(44) * i13) / 100;
                            player.addValue(44, i10);
                            i8 = i10;
                            i6 = i16;
                            i7 = i9;
                            break;
                        case 27:
                            i9 = 0;
                            i16 = 45;
                            i10 = (player.get(45) * i13) / 100;
                            player.addValue(45, i10);
                            i8 = i10;
                            i6 = i16;
                            i7 = i9;
                            break;
                        case 28:
                            i9 = 0;
                            i10 = (player.get(36) * i13) / 100;
                            player.addValue(36, i10);
                            i8 = i10;
                            i6 = i16;
                            i7 = i9;
                            break;
                        case 29:
                            int i22 = (i13 * player.get(37)) / 100;
                            player.addValue(37, i22);
                            i8 = i22;
                            i7 = 0;
                            i6 = 37;
                            break;
                        case 30:
                            i9 = 0;
                            int i23 = (player.get(38) * i13) / 100;
                            player.addValue(38, i23);
                            i8 = i23;
                            i6 = 38;
                            i7 = i9;
                            break;
                        case 31:
                            i9 = 0;
                            int i24 = (player.get(39) * i13) / 100;
                            player.addValue(39, i24);
                            i8 = i24;
                            i6 = 39;
                            i7 = i9;
                            break;
                        case 32:
                            i9 = 0;
                            i16 = 40;
                            i10 = (player.get(40) * i13) / 100;
                            player.addValue(40, i10);
                            i8 = i10;
                            i6 = i16;
                            i7 = i9;
                            break;
                        case 33:
                            i9 = 0;
                            i16 = 41;
                            i10 = (player.get(41) * i13) / 100;
                            player.addValue(41, i10);
                            i8 = i10;
                            i6 = i16;
                            i7 = i9;
                            break;
                        case 34:
                            i9 = 0;
                            i16 = 48;
                            i10 = (player.get(48) * i13) / 100;
                            player.addValue(48, i10);
                            i8 = i10;
                            i6 = i16;
                            i7 = i9;
                            break;
                        case 35:
                            i9 = 0;
                            i16 = 49;
                            i10 = (player.get(49) * i13) / 100;
                            player.addValue(49, i10);
                            i8 = i10;
                            i6 = i16;
                            i7 = i9;
                            break;
                        default:
                            switch (i) {
                                case 37:
                                    i9 = 0;
                                    i16 = 51;
                                    i10 = (player.get(51) * i13) / 100;
                                    player.addValue(51, i10);
                                    i8 = i10;
                                    i6 = i16;
                                    i7 = i9;
                                    break;
                                case 38:
                                    i9 = 0;
                                    i16 = 53;
                                    i10 = (player.get(53) * i13) / 100;
                                    player.addValue(53, i10);
                                    i8 = i10;
                                    i6 = i16;
                                    i7 = i9;
                                    break;
                                case 39:
                                    i9 = 0;
                                    i16 = 52;
                                    i10 = (player.get(52) * i13) / 100;
                                    player.addValue(52, i10);
                                    i8 = i10;
                                    i6 = i16;
                                    i7 = i9;
                                    break;
                                case 40:
                                    i9 = 0;
                                    i16 = 54;
                                    i10 = (player.get(54) * i13) / 100;
                                    player.addValue(54, i10);
                                    i8 = i10;
                                    i6 = i16;
                                    i7 = i9;
                                    break;
                                case 41:
                                    i9 = 0;
                                    i16 = 55;
                                    i10 = (player.get(55) * i13) / 100;
                                    player.addValue(55, i10);
                                    i8 = i10;
                                    i6 = i16;
                                    i7 = i9;
                                    break;
                                case 42:
                                    i9 = 0;
                                    i16 = 56;
                                    i10 = (player.get(56) * i13) / 100;
                                    player.addValue(56, i10);
                                    i8 = i10;
                                    i6 = i16;
                                    i7 = i9;
                                    break;
                                case 43:
                                    i9 = 0;
                                    i16 = 57;
                                    i10 = (player.get(57) * i13) / 100;
                                    player.addValue(57, i10);
                                    i8 = i10;
                                    i6 = i16;
                                    i7 = i9;
                                    break;
                                case 44:
                                    i9 = 0;
                                    i16 = 58;
                                    i10 = (player.get(58) * i13) / 100;
                                    player.addValue(58, i10);
                                    i8 = i10;
                                    i6 = i16;
                                    i7 = i9;
                                    break;
                                case 45:
                                    i9 = 0;
                                    i16 = 59;
                                    i10 = (player.get(59) * i13) / 100;
                                    player.addValue(59, i10);
                                    i8 = i10;
                                    i6 = i16;
                                    i7 = i9;
                                    break;
                                case 46:
                                    i9 = 0;
                                    i16 = 46;
                                    i10 = (player.get(46) * i13) / 100;
                                    player.addValue(46, i10);
                                    i8 = i10;
                                    i6 = i16;
                                    i7 = i9;
                                    break;
                                case 47:
                                    i9 = 0;
                                    i16 = 60;
                                    i10 = (player.get(60) * i13) / 100;
                                    player.addValue(60, i10);
                                    i8 = i10;
                                    i6 = i16;
                                    i7 = i9;
                                    break;
                                case 48:
                                    i9 = 0;
                                    i16 = 61;
                                    i10 = (player.get(61) * i13) / 100;
                                    player.addValue(61, i10);
                                    i8 = i10;
                                    i6 = i16;
                                    i7 = i9;
                                    break;
                                case 49:
                                    i9 = 0;
                                    i18 = 2;
                                    if (skill == null || skill.area == 30 || !processBattleKeepOutPower(player, i13, vector)) {
                                        if (i13 > 0 && player.isBattleStatus(getBufferBitValue(2))) {
                                            i13 /= 2;
                                        }
                                        if (!processBattleHpMpPower(player, 2, i13, i4, vector)) {
                                            addBufferBySpecial(i3, 2, i13, i15, player, battle, i4, player2);
                                        } else {
                                            battle.checkDie1Hp(player, null);
                                        }
                                    }
                                    i8 = i13;
                                    i6 = i18;
                                    i7 = i9;
                                    break;
                                case 50:
                                    i9 = 0;
                                    i13 = (i13 * player.get(29)) / 100;
                                    i18 = 2;
                                    if (skill == null || skill.area == 30 || !processBattleKeepOutPower(player, i13, vector)) {
                                        int i25 = (player2.getType() != 2 || skill == null || i13 >= 0 || player2.newReflection + i13 <= 0) ? i13 : 0;
                                        if (i25 < 0) {
                                            int iCalTouch = Battle.calTouch(player);
                                            if (player2 != null && player != player2) {
                                                iCalTouch -= player2.get(205);
                                            }
                                            if (iCalTouch > 700) {
                                                iCalTouch = 700;
                                            }
                                            if (iCalTouch > 0 && (i25 = i25 - ((iCalTouch * i25) / 1000)) > 0) {
                                                i25 = 0;
                                            }
                                        }
                                        if (i25 > 0 && player.isBattleStatus(getBufferBitValue(2))) {
                                            i25 /= 2;
                                        }
                                        i13 = i25;
                                        if (!processBattleHpMpPower(player, 2, i13, i4, vector)) {
                                            addBufferBySpecial(i3, 2, i13, i15, player, battle, i4, player2);
                                        } else {
                                            battle.checkDie1Hp(player, null);
                                        }
                                    }
                                    i8 = i13;
                                    i6 = i18;
                                    i7 = i9;
                                    break;
                                case 51:
                                    i11 = 0;
                                    if (i13 > 0 && player.isBattleStatus(getBufferBitValue(1))) {
                                        i13 /= 2;
                                    }
                                    i18 = 3;
                                    if (!processBattleHpMpPower(player, 3, i13, i4, vector)) {
                                        addBufferBySpecial(i3, 3, i13, i15, player, battle, i4, player2);
                                    }
                                    i7 = i11;
                                    i8 = i13;
                                    i6 = i18;
                                    break;
                                case 52:
                                    i11 = 0;
                                    i13 = (i13 * player.get(30)) / 100;
                                    if (i13 > 0 && player.isBattleStatus(getBufferBitValue(1))) {
                                        i13 /= 2;
                                    }
                                    i18 = 3;
                                    if (!processBattleHpMpPower(player, 3, i13, i4, vector)) {
                                        addBufferBySpecial(i3, 3, i13, i15, player, battle, i4, player2);
                                    }
                                    i7 = i11;
                                    i8 = i13;
                                    i6 = i18;
                                    break;
                                case 53:
                                    player.addValue(31, i13);
                                    i7 = 0;
                                    i8 = i13;
                                    i6 = 31;
                                    break;
                                case 54:
                                    i11 = 0;
                                    player.addValue(43, i13);
                                    i7 = i11;
                                    i8 = i13;
                                    i6 = i18;
                                    break;
                                case 55:
                                    player.addValue(42, i13);
                                    i7 = 0;
                                    i8 = i13;
                                    i6 = 42;
                                    break;
                                case 56:
                                    i12 = 0;
                                    i16 = 44;
                                    player.addValue(44, i13);
                                    i7 = i12;
                                    i8 = i13;
                                    break;
                                case 57:
                                    i12 = 0;
                                    i16 = 45;
                                    player.addValue(45, i13);
                                    i7 = i12;
                                    i8 = i13;
                                    break;
                                case 58:
                                    i12 = 0;
                                    player.addValue(36, i13);
                                    i7 = i12;
                                    i8 = i13;
                                    break;
                                case 59:
                                    player.addValue(37, i13);
                                    i7 = 0;
                                    i8 = i13;
                                    i6 = 37;
                                    break;
                                case 60:
                                    player.addValue(38, i13);
                                    i7 = 0;
                                    i8 = i13;
                                    i6 = 38;
                                    break;
                                case 61:
                                    player.addValue(39, i13);
                                    i8 = i13;
                                    i6 = 39;
                                    i7 = 0;
                                    break;
                                case 62:
                                    i12 = 0;
                                    i16 = 40;
                                    player.addValue(40, i13);
                                    i7 = i12;
                                    i8 = i13;
                                    break;
                                case 63:
                                    i12 = 0;
                                    i16 = 41;
                                    player.addValue(41, i13);
                                    i7 = i12;
                                    i8 = i13;
                                    break;
                                case 64:
                                    i12 = 0;
                                    i16 = 48;
                                    player.addValue(48, i13);
                                    i7 = i12;
                                    i8 = i13;
                                    break;
                                case 65:
                                    i12 = 0;
                                    i16 = 49;
                                    player.addValue(49, i13);
                                    i7 = i12;
                                    i8 = i13;
                                    break;
                                default:
                                    switch (i) {
                                        case 67:
                                            i12 = 0;
                                            i16 = 51;
                                            player.addValue(51, i13);
                                            i7 = i12;
                                            i8 = i13;
                                            break;
                                        case 68:
                                            i12 = 0;
                                            i16 = 53;
                                            player.addValue(53, i13);
                                            i7 = i12;
                                            i8 = i13;
                                            break;
                                        case 69:
                                            i12 = 0;
                                            i16 = 52;
                                            player.addValue(52, i13);
                                            i7 = i12;
                                            i8 = i13;
                                            break;
                                        case 70:
                                            i12 = 0;
                                            i16 = 54;
                                            player.addValue(54, i13);
                                            i7 = i12;
                                            i8 = i13;
                                            break;
                                        case 71:
                                            i12 = 0;
                                            i16 = 55;
                                            player.addValue(55, i13);
                                            i7 = i12;
                                            i8 = i13;
                                            break;
                                        case 72:
                                            i12 = 0;
                                            i16 = 56;
                                            player.addValue(56, i13);
                                            i7 = i12;
                                            i8 = i13;
                                            break;
                                        case 73:
                                            i12 = 0;
                                            i16 = 57;
                                            player.addValue(57, i13);
                                            i7 = i12;
                                            i8 = i13;
                                            break;
                                        case 74:
                                            i12 = 0;
                                            i16 = 58;
                                            player.addValue(58, i13);
                                            i7 = i12;
                                            i8 = i13;
                                            break;
                                        case 75:
                                            i12 = 0;
                                            i16 = 59;
                                            player.addValue(59, i13);
                                            i7 = i12;
                                            i8 = i13;
                                            break;
                                        case 76:
                                            i12 = 0;
                                            i16 = 46;
                                            player.addValue(46, i13);
                                            i7 = i12;
                                            i8 = i13;
                                            break;
                                        case 77:
                                            i12 = 0;
                                            i16 = 60;
                                            player.addValue(60, i13);
                                            i7 = i12;
                                            i8 = i13;
                                            break;
                                        case 78:
                                            i12 = 0;
                                            i16 = 61;
                                            player.addValue(61, i13);
                                            i7 = i12;
                                            i8 = i13;
                                            break;
                                        case 79:
                                            i12 = 0;
                                            player.removeBufferByStatus((byte) i13);
                                            i16 = 90;
                                            i7 = i12;
                                            i8 = i13;
                                            break;
                                        case 80:
                                            if (processBattleReborn(player, 0, 0, i4, vector)) {
                                                i5 = 0;
                                                break;
                                            }
                                            break;
                                        default:
                                            switch (i) {
                                                case 122:
                                                case 123:
                                                case 124:
                                                case 125:
                                                case 126:
                                                case 127:
                                                case 128:
                                                case 129:
                                                case 130:
                                                    i9 = 0;
                                                    int equipWeaponType3 = player.getEquipWeaponType();
                                                    if (i != 122) {
                                                    }
                                                    if (i != 123) {
                                                    }
                                                    if (i != 124) {
                                                    }
                                                    if (i != 125) {
                                                    }
                                                    if (i != 126) {
                                                    }
                                                    if (i != 174) {
                                                    }
                                                    if (i != 190) {
                                                    }
                                                    if (i != 192) {
                                                    }
                                                    if (i != 194) {
                                                    }
                                                    if (i != 127) {
                                                    }
                                                    if (i != 128) {
                                                    }
                                                    if (i != 129) {
                                                    }
                                                    i16 = 35;
                                                    player.addValue(35, i13);
                                                    i8 = i13;
                                                    i6 = i16;
                                                    i7 = i9;
                                                    break;
                                                default:
                                                    i5 = 0;
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    return;
                }
                i6 = i16;
            }
            if (i3 > 0 || i6 < 0) {
            }
            if (i8 == 0 && i15 == 0) {
                return;
            }
            int i26 = i3 - 1;
            int i27 = player.readAddValue;
            if (i == 178 && i8 < 0 && player.isTabStatus(1073741824)) {
                i27 = player.keepout_atk_time - (i7 - 1);
            }
            int i28 = i27;
            Buffer buffer = new Buffer(battle, (short) i6, i8, (byte) i15, (byte) i26, (short) i4, i28, player2);
            Tool.debug("Define.processBattlePower()增加buff,施法者是：" + player2.getName() + ", attrID=" + i6 + ", addStatus=" + i15 + ", lastRound=" + i26 + ", animeID=" + i4 + ", realAdd=" + i28);
            player.addBuffer(buffer);
            return;
        }
        i5 = 0;
        if (!processBattleReborn(player, (player.get(29) * i13) / 100, (i13 * player.get(30)) / 100, i4, vector)) {
            return;
        }
        i8 = i5;
        i7 = i8;
        i6 = -1;
        if (i3 > 0) {
        }
    }

    public static void addBufferBySpecial(int i, int i2, int i3, int i4, Player player, Battle battle, int i5, Player player2) {
        if (i4 == 30 && i > 0 && i2 >= 0) {
            if (i3 == 0 && i4 == 0) {
                return;
            }
            player.addBuffer(new Buffer(battle, (short) i2, i3, (byte) i4, (byte) (i - 1), (short) i5, player.readAddValue, player2));
        }
    }

    public static boolean processBattleReborn(Player player, int i, int i2, int i3, Vector vector) {
        if (!player.isDead() || player.isBattleStatus(getBufferBitValue(30))) {
            return false;
        }
        player.clearBufferList(true);
        player.addValue(2, i);
        Control controlCreateBattleTargetEffect = Control.createBattleTargetEffect(player.position, i, 18, i3);
        if (vector != null) {
            vector.addElement(controlCreateBattleTargetEffect);
        }
        if (i2 != 0) {
            player.addValue(3, i2);
        }
        return true;
    }

    private static boolean processBattleKeepOutPower(Player player, int i, Vector vector) {
        if (player == null || i >= 0 || player.keepout_atk_time <= 0) {
            return false;
        }
        int i2 = !player.isTabStatus(1073741824) ? InputDeviceCompat.SOURCE_STYLUS : 2;
        player.setTabStatus(true, 1073741824);
        Control controlCreateBattleTargetEffect = Control.createBattleTargetEffect(false, player.position, 0, i2, 0);
        if (vector != null) {
            vector.addElement(controlCreateBattleTargetEffect);
        }
        return true;
    }

    public static boolean processBattleHpMpPower(Player player, int i, int i2, int i3, Vector vector) {
        return processBattleHpMpPower(player, i, i2, i3, vector, false);
    }

    public static boolean processBattleHpMpPower(Player player, int i, int i2, int i3, Vector vector, boolean z) {
        if (player == null || player.isDead()) {
            return false;
        }
        player.addValue(i, i2);
        int i4 = 2;
        if (i != 2) {
            i4 = 66;
        } else if (player.isDeadNoWithDelay()) {
            i4 = 10;
        }
        Control controlCreateBattleTargetEffect = Control.createBattleTargetEffect(z, player.position, i2, i4, i3);
        if (vector == null) {
            return true;
        }
        vector.addElement(controlCreateBattleTargetEffect);
        return true;
    }

    public static boolean processWorldPower(Player player, int i, short s) {
        if (player == null || i <= 0) {
            return false;
        }
        switch (i) {
            case 49:
                addValuePlayer(player, 2, s, false, -1);
                return true;
            case 50:
                addValuePlayer(player, 2, s, true, 29);
                return true;
            case 51:
                addValuePlayer(player, 3, s, false, -1);
                return true;
            case 52:
                addValuePlayer(player, 3, s, true, 30);
                return true;
            default:
                return false;
        }
    }

    public static void addValuePlayer(Player player, int i, int i2, boolean z, int i3) {
        if (player == null) {
            return;
        }
        player.addValue(i, z ? (player.get(i3) * i2) / 100 : i2);
        Model pet = player.getPet();
        if (pet != null) {
            pet.addValue(i, z ? (pet.get(i3) * i2) / 100 : i2);
        }
        Model[] merList = player.getMerList();
        if (merList != null) {
            for (Model model : merList) {
                Mercenary mercenary = (Mercenary) model;
                if (mercenary != null) {
                    mercenary.addValue(i, z ? (mercenary.get(i3) * i2) / 100 : i2);
                    Model pet2 = mercenary.getPet();
                    if (pet2 != null) {
                        pet2.addValue(i, z ? (pet2.get(i3) * i2) / 100 : i2);
                    }
                }
            }
        }
    }

    public static String getPowerDesc(int i, short s) {
        return getPowerDesc(i, s, null);
    }

    public static String getPowerDesc(int i, short s, Object obj) {
        return getPowerDesc(i, s, (short) 0, obj, true);
    }

    public static String getPowerDesc(int i, short s, short s2, boolean z) {
        return getPowerDesc(i, s, s2, null, z);
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static java.lang.String getPowerDesc(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r24v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public static String getSkillTypeString(byte b) {
        if (b >= 0) {
            String[] strArr = skillTypeText;
            if (b < strArr.length) {
                return strArr[b];
            }
        }
        return "skillType_" + ((int) b);
    }

    public static String getSkillWeaponString(byte b) {
        if (b >= 0) {
            String[] strArr = skillWeaponText;
            if (b < strArr.length) {
                return strArr[b];
            }
        }
        return "weapon_" + ((int) b);
    }

    public static String getSkillAreaString(int i) {
        if (i >= 0) {
            String[] strArr = skillAreaText;
            if (i < strArr.length) {
                return strArr[i];
            }
        }
        return "skillArea_" + i;
    }

    public static String getSkillPositionString(byte b) {
        if (b >= 0) {
            String[] strArr = skillPositionText;
            if (b < strArr.length) {
                return strArr[b];
            }
        }
        return "skillPos_" + ((int) b);
    }

    public static String getGradeString(byte b, boolean z) {
        if (b >= 0) {
            String[] strArr = gradeText;
            if (b >= strArr.length) {
                return "Tất cả";
            }
            if (z && b == 1) {
                return "Ưu tú";
            }
            return strArr[b];
        }
        return "Tất cả";
    }

    public static String getMonsterAIConditionString(byte b) {
        if (b >= 0) {
            String[] strArr = monsterAIConditionText;
            if (b < strArr.length) {
                return strArr[b];
            }
        }
        return "condition_" + ((int) b);
    }

    public static String getMonsterAIString(byte b) {
        if (b >= 0) {
            String[] strArr = monsterAIText;
            if (b < strArr.length) {
                return strArr[b];
            }
        }
        return "AI_" + ((int) b);
    }

    public static String getMonsterTypeString(byte b) {
        if (b >= 0) {
            String[] strArr = monsterTypeText;
            if (b < strArr.length) {
                return strArr[b];
            }
        }
        return "monsterType_" + ((int) b);
    }

    public static String getMonsterGroupTypeString(byte b) {
        if (b >= 0) {
            String[] strArr = monsterGroupTypeText;
            if (b < strArr.length) {
                return strArr[b];
            }
        }
        return "groupType_" + ((int) b);
    }

    public static String getItemTypeString(byte b) {
        if (b >= 0) {
            String[] strArr = itemTypeText;
            if (b < strArr.length) {
                return strArr[b];
            }
        }
        return "itemtype_" + ((int) b);
    }

    public static boolean isOneHandWeapon(int i, int i2) {
        if (isNullHand(i, i2)) {
            return false;
        }
        if (!isTwoHand(i, i2) || i == 24 || i2 == 24) {
            return isNoHeavyTypeWeapon(i) || isNoHeavyTypeWeapon(i2);
        }
        return false;
    }

    public static boolean isValidSword(int i, int i2) {
        return isValidOneSword(i, i2) || isValidTwoSword(i, i2);
    }

    public static boolean isValidBlade(int i, int i2) {
        return isValidOneBlade(i, i2) || isValidTwoBlade(i, i2);
    }

    public static boolean isValidHeavy(int i, int i2) {
        return isValidOneHeavy(i, i2) || isValidTwoHeavy(i, i2);
    }

    public static boolean isValidCrossrow(int i, int i2) {
        return isValidOneCrossrow(i, i2) || isValidTwoCrossrow(i, i2);
    }

    public static boolean isValidGun(int i, int i2) {
        return isValidOneGun(i, i2) || isValidTwoGun(i, i2);
    }

    public static boolean isValidHammer(int i, int i2) {
        return isValidOneHammer(i, i2) || isValidTwoHammer(i, i2);
    }

    public static boolean isValidFan(int i, int i2) {
        return isValidTwoFan(i, i2);
    }

    public static String getSexString(byte b) {
        if (b >= 0) {
            String[] strArr = sexTEXT;
            if (b < strArr.length) {
                return strArr[b];
            }
        }
        return "sex_" + ((int) b);
    }

    public static String getRaceString(int i) {
        if (i >= 0) {
            String[] strArr = raceText;
            if (i < strArr.length) {
                return strArr[i];
            }
        }
        return "race_" + i;
    }

    public static String getJobString(byte b) {
        if (b >= 0) {
            String[] strArr = jobText;
            if (b < strArr.length) {
                return strArr[b];
            }
        }
        return "job_" + ((int) b);
    }

    public static String getJobInfoString(byte b) {
        if (b >= 0) {
            String[] strArr = jobInfoText;
            if (b < strArr.length) {
                return strArr[b];
            }
        }
        return "jobinfo_" + ((int) b);
    }

    public static byte getJobByRace(int i, int i2) {
        byte[] bArr;
        if (i >= 0) {
            byte[][] bArr2 = raceJobList;
            if (i < bArr2.length && (bArr = bArr2[i]) != null && i2 >= 0 && i2 < bArr.length) {
                return bArr[i2];
            }
        }
        return (byte) 3;
    }

    public static String getRankString(byte b) {
        if (b >= 0) {
            String[] strArr = rankText;
            if (b >= strArr.length) {
                return "";
            }
            if (b == 0) {
                return "--";
            }
            return strArr[b];
        }
        return "";
    }

    public static String getBuildingText(int i) {
        if (i >= 0) {
            String[] strArr = buildingText;
            if (i < strArr.length) {
                if (i == 0) {
                    return GameText.STR_LEVEL;
                }
                return strArr[i];
            }
        }
        return "building_" + i;
    }

    public static String getBuildingText2(int i) {
        if (i >= 0) {
            String[] strArr = buildingText;
            if (i < strArr.length) {
                if (i == 0) {
                    return "Q.Gia";
                }
                return strArr[i];
            }
        }
        return "building_" + i;
    }

    public static String getSearchMemText(int i) {
        if (i >= 0) {
            String[] strArr = searchMemText;
            if (i < strArr.length) {
                return strArr[i];
            }
        }
        return "searchMem_" + i;
    }

    public static String getAtkTypeString(byte b) {
        if (b >= 0) {
            String[] strArr = AtkTypeText;
            if (b < strArr.length) {
                return strArr[b];
            }
        }
        return "atkType_" + ((int) b);
    }

    public static String getBufferString(int i) {
        if (i >= 0) {
            String[] strArr = bufferText;
            if (i < strArr.length) {
                return strArr[i];
            }
        }
        return "buffer_" + i;
    }

    public static byte getBufferType(int i) {
        return getBufferType(i, false);
    }

    public static byte getBufferType(long j, boolean z) {
        if (z) {
            return ((j >= getBufferBitValue(1) && j <= getBufferBitValue(10)) || j == getBufferBitValue(30) || j == getBufferBitValue(31)) ? (byte) 26 : (byte) 25;
        }
        return ((j >= 1 && j <= 10) || j == 30 || j == 31) ? (byte) 26 : (byte) 25;
    }

    public static String getBufferInfoString(int i) {
        if (i >= 0) {
            String[] strArr = bufferInfoText;
            if (i < strArr.length) {
                return strArr[i];
            }
        }
        return "buffer_" + i;
    }

    public static boolean isPetTalentSkill(short s) {
        byte typeBySkillID = getTypeBySkillID(s);
        return typeBySkillID == 1 || typeBySkillID == 2;
    }

    public static String getMercenaryFightString(int i) {
        if (i >= 0) {
            String[] strArr = mercenaryFight;
            if (i < strArr.length) {
                return strArr[i];
            }
        }
        return "mercenaryFight_" + i;
    }

    public static String getGoodsTypeText(int i) {
        String[] strArr = goodsTypeText;
        if (Tool.isArrayIndexOutOfBounds(i, strArr)) {
            return null;
        }
        return strArr[i];
    }

    public static byte getGoodsType(int i) {
        int[] iArr = goodsType;
        if (Tool.isArrayIndexOutOfBounds(i, iArr)) {
            return (byte) -1;
        }
        return (byte) iArr[i];
    }

    public static int getGoodsIcon(int i) {
        int[] iArr = goodsIcon;
        if (Tool.isArrayIndexOutOfBounds(i, iArr)) {
            return iArr[iArr.length - 1];
        }
        return iArr[i];
    }

    public static String getPurchaseTypeText(int i) {
        String[] strArr = purchaseTypeText;
        if (Tool.isArrayIndexOutOfBounds(i, strArr)) {
            return null;
        }
        return strArr[i];
    }

    public static byte getPurchaseType(int i) {
        byte[] bArr = purchaseType;
        if (Tool.isArrayIndexOutOfBounds(i, bArr)) {
            return (byte) -1;
        }
        return bArr[i];
    }

    public static int getPurchaseIcon(int i) {
        int[] iArr = purchaseIcon;
        if (Tool.isArrayIndexOutOfBounds(i, iArr)) {
            return iArr[0];
        }
        return iArr[i];
    }

    public static String getGoodsLevelText(byte b) {
        String[] strArr = goodsLevelText;
        if (Tool.isArrayIndexOutOfBounds(b, strArr)) {
            return strArr[0];
        }
        return strArr[b];
    }

    public static String getNearStr(int i) {
        String[] strArr = NEARSTR;
        if (Tool.isArrayIndexOutOfBounds(i, strArr)) {
            return "near_" + i;
        }
        return strArr[i];
    }

    public static String getAdminStr(int i) {
        if (i > 10) {
            return "";
        }
        String[] strArr = ADMINSTR;
        if (Tool.isArrayIndexOutOfBounds(i, strArr)) {
            return "admin_" + i;
        }
        return strArr[i];
    }

    public static String getCountryBookText(int i) {
        String[] strArr = countryBooks;
        if (Tool.isArrayIndexOutOfBounds(i, strArr)) {
            return "countryBook_" + i;
        }
        return strArr[i];
    }

    public static String getResourseText(int i, int i2) {
        switch (i) {
            case 1000:
                return i2 + GameText.STR_COUNTRY_WOOD;
            case 1001:
                return i2 + GameText.STR_COUNTRY_STONE;
            case 1002:
                return i2 + GameText.STR_COUNTRY_IRON;
            default:
                return "Dữ liệu lỗi ";
        }
    }
}
