
package neptune.helper;

import java.util.Iterator;

import neptune.settings.ListSetting;

public class FriendHelper {
    public static ListSetting friends;
    public static ListSetting bots;

    static {
        FriendHelper.friends = new ListSetting("Woldan");
        FriendHelper.bots = new ListSetting("[CR]");
    }

    public static boolean isFriend(final String string) {
        if (string != null) {
            for (String s : (Iterable<String>) FriendHelper.friends.getValues()) {
                if (s.equals(string)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isBot(final String string) {
        if (string != null) {
            for (String s : (Iterable<String>) FriendHelper.bots.getValues()) {
                if (string.contains(s)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void addFriend(final String string) {
        FriendHelper.friends.getValues().add(string);
        FriendHelper.friends.calculateHeight();
    }

    public static boolean isBlack(final String string) {
        return isBot(string) || isFriend(string);
    }
}
