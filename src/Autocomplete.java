import java.util.*;

public class Autocomplete {

    HashMap<String, Integer> queries = new HashMap<>();

    public void addQuery(String q) {
        queries.put(q, queries.getOrDefault(q, 0) + 1);
    }

    public List<String> search(String prefix) {

        List<String> results = new ArrayList<>();

        for (String q : queries.keySet()) {
            if (q.startsWith(prefix)) {
                results.add(q);
            }
        }

        return results;
    }

    public static void main(String[] args) {

        Autocomplete ac = new Autocomplete();

        ac.addQuery("java tutorial");
        ac.addQuery("javascript guide");

        System.out.println(ac.search("jav"));
    }
}