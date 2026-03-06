import java.util.*;

public class MultiLevelCache {

    LinkedHashMap<String, String> L1 = new LinkedHashMap<>(100, 0.75f, true);
    HashMap<String, String> L2 = new HashMap<>();

    public String getVideo(String id) {

        if (L1.containsKey(id)) {
            System.out.println("L1 HIT");
            return L1.get(id);
        }

        if (L2.containsKey(id)) {
            System.out.println("L2 HIT");
            L1.put(id, L2.get(id));
            return L2.get(id);
        }

        System.out.println("DB HIT");

        String video = "VideoData";

        L2.put(id, video);

        return video;
    }

    public static void main(String[] args) {

        MultiLevelCache cache = new MultiLevelCache();

        cache.getVideo("video123");
        cache.getVideo("video123");
    }
}