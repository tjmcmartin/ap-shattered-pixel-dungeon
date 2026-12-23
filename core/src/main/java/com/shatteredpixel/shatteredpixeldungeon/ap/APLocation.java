package com.shatteredpixel.shatteredpixeldungeon.ap;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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

    public enum LocationTypes {
        FLOOR_CLEARS (500, 999),
        ENEMY_KILLS (0, 499),
        BOSS_KILLS(1500, 1999),
        ROOM_ITEMS (1000, 1499),
        SEWERS_LOOT_LOCATIONS (2000, 2199),
        PRISON_LOOT_LOCATIONS (2200, 2399),
        CAVES_LOOT_LOCATIONS (2400, 2599),
        CITY_LOOT_LOCATIONS (2600, 2799),
        HALLS_LOOT_LOCATIONS (2800, 2999),
        PRISON_SHOP_LOCATION (3000, 3199),
        CAVES_SHOP_LOCATIONS (3200, 3399),
        CITY_SHOP_LOCATIONS (3400, 3599),
        HALLS_SHOP_LOCATIONS (3600, 3799);

        private long startID;
        private long endID;

        private LocationTypes(long startID, long endID) {
            this.startID = startID;
            this.endID = endID;

            for (HeroClass clazz : HeroClass.values()) {
                checked.put(clazz, new LinkedHashMap<>());
            }
        }

        public final HashMap<HeroClass, LinkedHashMap<Long, Boolean>> checked = new HashMap<>();

        public String title() {
            return Messages.get(this, name() + ".title");
        }

        public Collection<Long> locations(HeroClass cls) {
            return checked.get(cls).keySet();
        }

        public int totalLocations(HeroClass cls) {
            return checked.get(cls).size();
        }

        public int totalChecked(HeroClass cls) {
            int checkedTotal = 0;
            for (boolean locChecked : checked.get(cls).values()) {
                if (locChecked) checkedTotal++;
            }
            return checkedTotal;
        }


        public boolean isIncluded() {
            //TODO change this to read from options
            return true;
        }

        public String regionID() {
            Pattern pattern = Pattern.compile("^(.+?)_");
            Matcher matcher = pattern.matcher(this.name());

            matcher.find();

            return matcher.group(1);
        }

        public boolean hasLocation(long location) {
            long normalizedID = (location-20000)%5000;
            return (normalizedID >= startID && normalizedID <= endID);
        }

        public boolean checked(long location, HeroClass cls) {
            return checked.get(cls).get(location);
        }

        public long idFromLocation(long location) {
            return (location-20000)%5000 - startID;
        }

        public void markChecked(long location, HeroClass cls) {
            checked.get(cls).put(location, true);
        }

        public static LocationTypes byLocation(long location) {
            for (LocationTypes type : values()) {
                if (type.hasLocation(location)) return type;
            }

            return null;
        }

        public static boolean isChecked(long location) {
            LocationTypes type = byLocation(location);
            return (type != null) && type.hasLocation(location);
        }

        public static void populate(Collection<Long> locations) {

            for (long location : locations) {

                int heroID = (int) ((location-20000f) / 5000f);
                HeroClass clazz = HeroClass.byID(heroID);

                LocationTypes type = byLocation(location);

                if (APManager.locationIncluded(location, type)) {
                    type.checked.get(clazz).put(location, false);
                }
            }
        }

    }

    public enum ShopLocationType {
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
        ShopLocationType(long startApid, int region) {
            this.startApid = startApid;
            this.region = region;
        }

        public static ShopLocationType fromString(String name) {
            for (ShopLocationType location : values()) {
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

        public static ShopLocationType byDepth(int depth) {
            return fromString( Dungeon.hero.heroClass.name() + "_" + BY_DEPTH.get(depth) );
        }
    }

    public enum LootLocationType {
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
        LootLocationType(long startApid, int region) {
            this.startApid = startApid;
            this.region = region;
        }

        public static LootLocationType fromString(String name) {
            for (LootLocationType location : values()) {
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

        public static LootLocationType byDepth(int depth) {
            return fromString( Dungeon.hero.heroClass.name() + "_" + nameFromDepth(depth) );
        }
    }

    public static Map<String, Long> table;

    public static void setTable(Map<String,Long> table) {
        APLocation.table = table;
        LocationTypes.populate(table.values());
    }

    public static void check(long location) {
        LocationTypes type = APLocation.LocationTypes.byLocation(location);
        type.markChecked(location, Dungeon.hero.heroClass);
    }

    public static long fromString(String name) {
        Long id = table.get(name);
        return (id != null) ? id : 0;
    }

    public static long fromNames(HeroClass heroClass, Class<?> roomClass) {
        return fromString( Messages.capitalize( heroClass.name().toLowerCase() ) + " " + roomClass.getSimpleName().replaceAll("(?<=[a-z])(?=[A-Z])", " ") );
    }

    public static boolean isLootLocation(long location) {
        return LocationTypes.SEWERS_LOOT_LOCATIONS.hasLocation(location)
                || LocationTypes.PRISON_LOOT_LOCATIONS.hasLocation(location)
                || LocationTypes.CAVES_LOOT_LOCATIONS.hasLocation(location)
                || LocationTypes.CITY_LOOT_LOCATIONS.hasLocation(location)
                || LocationTypes.HALLS_LOOT_LOCATIONS.hasLocation(location);
    }
}
