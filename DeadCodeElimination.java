import java.util.*;

public class DeadCodeElimination {

    static Set<String> findDeadVertices(
            Map<String, List<String>> cfg,
            String entry) {

        Set<String> visited = new HashSet<>();

        Deque<String> stack = new ArrayDeque<>();

        stack.push(entry);

        while (!stack.isEmpty()) {

            String curr = stack.pop();

            if (visited.contains(curr))
                continue;

            visited.add(curr);

            List<String> next =
                    cfg.getOrDefault(curr,Collections.emptyList());

            for (int i = next.size() - 1; i >= 0; i--) {

                if (!visited.contains(next.get(i)))
                    stack.push(next.get(i));
            }
        }

        Set<String> dead =new HashSet<>(cfg.keySet());

        dead.removeAll(visited);

        return dead;
    }

    static void dfsPostOrder(String node, Map<String, List<String>> cfg, Set<String> visited, List<String> order) {

        visited.add(node);

        for (String next :
                cfg.getOrDefault( node, Collections.emptyList())) {

            if (!visited.contains(next))
                dfsPostOrder(next,cfg,visited,order);
        }

        order.add(node);
    }

    public static void main(String[] args) {

        Map<String, List<String>> cfg = new HashMap<>();

        cfg.put("V0", Arrays.asList("V1", "V2"));

        cfg.put("V1", Arrays.asList("V3", "V4"));

        cfg.put("V2", Arrays.asList("V5"));

        cfg.put("V3", Arrays.asList("V6"));

        cfg.put("V4", Arrays.asList("V6"));

        cfg.put("V5", Arrays.asList("V6"));

        cfg.put("V6", Arrays.asList("V8"));

        cfg.put("V7", Arrays.asList("V8"));

        cfg.put("V8", new ArrayList<>());

        Set<String> dead = findDeadVertices(cfg, "V0");

        System.out.println("Dead Vertices: " + dead);

        List<String> order = new ArrayList<>();

        dfsPostOrder( "V0", cfg, new HashSet<>(), order);

        System.out.println("Post Order: " + order);
    }
}