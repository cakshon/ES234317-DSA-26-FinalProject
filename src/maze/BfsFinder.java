/**
 * ES234317-Algorithm and Data Structures
 * Semester Ganjil, 2026/2027
 * Group Capstone Project
 * Group #5
 * 1 - 5026251019 - Alberto Marcelo Payong Dahe Belolu (Bartsdentt)
 * 2 - 5026251121 - Husam Al Ghazali Putra Slamwa (husamalghazali)
 * 3 - 5026251066 - Chandika Daffa Aqil Radhitya (chandikadaffa)
 */


package maze;

import java.util.*;

public final class BfsFinder implements PathFinder {
    @Override
    public List<Cell> path(Maze maze, Cell from, Cell to) {
        if (maze == null || from == null || to == null
                || !maze.open(from) || !maze.open(to)) {
            return List.of();
        }

        Queue<Cell> queue = new ArrayDeque<>();
        Set<Cell> discovered = new HashSet<>();
        Map<Cell, Cell> parents = new HashMap<>();
        queue.add(from);
        discovered.add(from);
        while (!queue.isEmpty()) {
            Cell current = queue.remove();
            if (current.equals(to)) {
                break;
            }

            for (Cell neighbour : maze.neighbours(current)) {
                if (discovered.add(neighbour)) {
                    parents.put(neighbour, current);
                    queue.add(neighbour);
                }
            }
        }

        if (!discovered.contains(to)) {
            return List.of();
        }

        List<Cell> route = new ArrayList<>();
        Cell current = to;
        while (current != null) {
            route.add(current);

            if (current.equals(from)) {
                break;
            }

            current = parents.get(current);
        }

        Collections.reverse(route);
        return route;
    }
}
