package com.shatteredpixel.shatteredpixeldungeon.ap;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;

import java.util.HashMap;
import java.util.Map;

public class APLocation {

    /* APID MAP
    *********** WARRIOR 20,000-24,999 **********
    * 20,000-20,099 first enemy kills
    * 20,500-20,699 level clears
    * 21,000-21,099 room items
    * 21,500-21,999 boss clears
    * 22,000-22,999 loot items
    * 23,000-23,999 shop items
    *
    *********** MAGE 25,000-29,999 **********
    * 25,000-25,099 first enemy kills
    * 25,500-25,699 level clears
    * 26,000-26,099 room items
    * 26,500-26,999 boss clears
    * 27,000-27,999 loot items
    * 28,000-28,999 shop items
    *
    *********** ROGUE 30,000-34,999 **********
    * 30,000-30,099 first enemy kills
    * 30,500-30,699 level clears
    * 31,000-31,099 room items
    * 31,500-31,999 boss clears
    * 32,000-32,999 loot items
    * 33,000-33,999 shop items
    *
    ********** HUNTRESS 35,000-39,999 **********
    * 35,000-35,099 first enemy kills
    * 35,500-35,699 level clears
    * 36,000-36,099 room items
    * 36,500-36,999 boss clears
    * 37,000-37,999 loot items
    * 38,000-38,999 shop items
    *
    *********** DUELIST 40,000-44,999 **********
    * 40,000-40,099 first enemy kills
    * 40,500-40,699 level clears
    * 41,000-41,099 room items
    * 41,500-41,999 boss clears
    * 42,000-42,999 loot items
    * 43,000-43,999 shop items
    *
    *********** CLERIC 45,000-49,999 ***********
    * 45,000-45,099 first enemy kills
    * 45,500-45,699 level clears
    * 46,000-46,099 room items
    * 46,500-46,999 boss clears
    * 47,000-47,999 loot items
    * 48,000-48,999 shop items
    *
    ********* GLOBAL 50,000+ *********
    * 50,000-50,999 global shop items
    *
    */

    public enum shopLocationType {
        WARRIOR_PRISON (23000, 0),
        WARRIOR_CAVES (23200, 1),
        WARRIOR_CITY (23400, 2),
        WARRIOR_HALLS (23600, 3),
        MAGE_PRISON (28000, 0),
        MAGE_CAVES (28200, 1),
        MAGE_CITY (28400, 2),
        MAGE_HALLS (28600, 3),
        ROGUE_PRISON (33000, 0),
        ROGUE_CAVES (33200, 1),
        ROGUE_CITY (33400, 2),
        ROGUE_HALLS (33600, 3),
        HUNTRESS_PRISON (38000, 0),
        HUNTRESS_CAVES (38200, 1),
        HUNTRESS_CITY (38400, 2),
        HUNTRESS_HALLS (38600, 3),
        DUELIST_PRISON (43000, 0),
        DUELIST_CAVES (43200, 1),
        DUELIST_CITY (43400, 2),
        DUELIST_HALLS (43600, 3),
        CLERIC_PRISON (48000, 0),
        CLERIC_CAVES (48200, 1),
        CLERIC_CITY (48400, 2),
        CLERIC_HALLS (48600 ,3),
        GLOBAL (50000, -1);

        public final long startApid;
        public final int region;
        shopLocationType(long startApid, int region) {
            this.startApid = startApid;
            this.region = region;
        }

        public static shopLocationType fromString(String name) {
            for (shopLocationType location : values()) {
                if (location.name().equals(name)) {
                    return location;
                }
            }
            return null;
        }

        private static final Map<Integer, String> BY_DEPTH = Map.of(
                6, "PRISON",
                11, "CAVES",
                16, "CITY",
                20, "HALLS"
        );

        public static shopLocationType byDepth(int depth) {
            return fromString( Dungeon.hero.heroClass.name() + "_" + BY_DEPTH.get(depth) );
        }
    }

    public enum lootLocationType {
        WARRIOR_SEWERS (22000, 0),
        WARRIOR_PRISON (22200, 1),
        WARRIOR_CAVES (22400, 2),
        WARRIOR_CITY (22600, 3),
        WARRIOR_HALLS (22800, 4),
        MAGE_SEWERS (27000, 0),
        MAGE_PRISON (27200, 1),
        MAGE_CAVES (27400, 2),
        MAGE_CITY (27600, 3),
        MAGE_HALLS (27800, 4),
        ROGUE_SEWERS (32000, 0),
        ROGUE_PRISON (32200, 1),
        ROGUE_CAVES (32400, 2),
        ROGUE_CITY (32600, 3),
        ROGUE_HALLS (32800, 4),
        HUNTRESS_SEWERS (37000, 0),
        HUNTRESS_PRISON (37200, 1),
        HUNTRESS_CAVES (37400, 2),
        HUNTRESS_CITY (37600, 3),
        HUNTRESS_HALLS (37800, 4),
        DUELIST_SEWERS (42000, 0),
        DUELIST_PRISON (42200, 1),
        DUELIST_CAVES (42400, 2),
        DUELIST_CITY (42600, 3),
        DUELIST_HALLS (42800, 4),
        CLERIC_SEWERS (47000, 0),
        CLERIC_PRISON (47200, 1),
        CLERIC_CAVES (47400, 2),
        CLERIC_CITY (47600, 3),
        CLERIC_HALLS (47800 , 4);

        public final long startApid;
        public final int region;
        lootLocationType(long startApid, int region) {
            this.startApid = startApid;
            this.region = region;
        }

        public static lootLocationType fromString(String name) {
            for (lootLocationType location : values()) {
                if (location.name().equals(name)) {
                    return location;
                }
            }
            return null;
        }

        public static String nameFromDepth(int depth) {
            switch(depth) {
                case 1: case 2: case 3: case 4:
                    return "SEWERS";
                case 6: case 7: case 8: case 9:
                    return "PRISON";
                case 11: case 12: case 13: case 14:
                    return "CAVES";
                case 16: case 17: case 18: case 19:
                    return "CITY";
                case 21: case 22: case 23: case 24:
                    return "HALLS";
                default:
                    return null;
            }
        }

        public static lootLocationType byDepth(int depth) {
            return fromString( Dungeon.hero.heroClass.name() + "_" + nameFromDepth(depth) );
        }
    }

    public static Map<String, Long> table;

    public static void setTable(Map<String,Long> table) {
        APLocation.table = table;
    }

    public static long fromString(String name) {
        Long id = table.get(name);
        return (id != null) ? id : 0;
    }

    public static long fromNames(HeroClass heroClass, Class<?> roomClass) {
        return fromString( Messages.capitalize( heroClass.name().toLowerCase() ) + " " + roomClass.getSimpleName().replaceAll("(?<=[a-z])(?=[A-Z])", " ") );
    }
}
