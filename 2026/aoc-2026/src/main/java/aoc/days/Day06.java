package aoc.days;

import aoc.Day;
import aoc.util.Pair;

import java.util.*;
import java.util.stream.Collectors;

public class Day06 implements Day {
    Pair<Integer, Integer> FIXED_1 = Pair.from(47, 30);
    Pair<Integer, Integer> FIXED_2 = Pair.from(29, 59);
    Pair<Integer, Integer> FIXED_3 = Pair.from(56, 35);
    int TARGET_ENTRY = 2026;

    public Day06() {
    }

    public Day06(Pair<Integer, Integer> fixed1, Pair<Integer, Integer> fixed2, Pair<Integer, Integer> fixed3, int targetEntry) {
        this.FIXED_1 = fixed1;
        this.FIXED_2 = fixed2;
        this.FIXED_3 = fixed3;
        this.TARGET_ENTRY = targetEntry;
    }

    @Override
    public String part1(List<String> input) {
        Map<Integer, Set<Integer>> adjacencyList = generateAdjacencyList(input);

        Set<Integer> corners = adjacencyList.keySet().stream().filter(key -> adjacencyList.get(key).size() == 2).collect(Collectors.toSet());
        Set<Integer> edges = adjacencyList.keySet().stream().filter(key -> adjacencyList.get(key).size() == 3).collect(Collectors.toSet());

        int[][] grid = generateGrid(edges, corners, adjacencyList);

        return "" + grid[grid.length / 2][grid.length / 2];
    }

    @Override
    public String part2(List<String> input) {
        Map<Integer, Set<Integer>> adjacencyList = generateAdjacencyList(input);

        Set<Integer> corners = adjacencyList.keySet().stream().filter(key -> adjacencyList.get(key).size() == 2).collect(Collectors.toSet());
        Set<Integer> edges = adjacencyList.keySet().stream().filter(key -> adjacencyList.get(key).size() == 3).collect(Collectors.toSet());

        int[][] grid = generateGrid(edges, corners, adjacencyList);
        Pair<Integer, Integer>[][] coordinates = new Pair[grid.length][grid[0].length];

        Pair<Integer, Integer> TRANSFORMED_FIRST = FIXED_1;
        Pair<Integer, Integer> TRANSFORMED_SECOND = FIXED_2;
        Pair<Integer, Integer> TRANSFORMED_THIRD = FIXED_3;
        Pair<Integer, Integer> ORIGINAL_FIRST = null;
        Pair<Integer, Integer> ORIGINAL_SECOND = null;
        Pair<Integer, Integer> ORIGINAL_THIRD = null;

        for (int y = 0; y < grid.length; y++) {
            for (int x = 0; x < grid[y].length; x++) {
                if (grid[x][y] == 1) {
                    coordinates[x][y] = TRANSFORMED_FIRST;
                    ORIGINAL_FIRST = Pair.from(x, y);
                }
                if (grid[x][y] == 2) {
                    coordinates[x][y] = TRANSFORMED_SECOND;
                    ORIGINAL_SECOND = Pair.from(x, y);
                }
                if (grid[x][y] == 3) {
                    coordinates[x][y] = TRANSFORMED_THIRD;
                    ORIGINAL_THIRD = Pair.from(x, y);
                }
            }
        }
        assert ORIGINAL_FIRST != null;
        assert ORIGINAL_SECOND != null;
        assert ORIGINAL_THIRD != null;

        boolean foundOrientation = false;

        for (int i = 0; i < 4; i++) {
            rotateGrid(grid);
            rotateGrid(coordinates);

            for (int y = 0; y < grid.length; y++) {
                for (int x = 0; x < grid[y].length; x++) {
                    if (grid[x][y] == 1) {
                        ORIGINAL_FIRST = Pair.from(x, y);
                    }
                    if (grid[x][y] == 2) {
                        ORIGINAL_SECOND = Pair.from(x, y);
                    }
                    if (grid[x][y] == 3) {
                        ORIGINAL_THIRD = Pair.from(x, y);
                    }
                }
            }
            if (orientationMatches(ORIGINAL_FIRST, ORIGINAL_SECOND, ORIGINAL_THIRD, TRANSFORMED_FIRST, TRANSFORMED_SECOND, TRANSFORMED_THIRD)) {
                foundOrientation = true;
                break;
            }
        }

        if (!foundOrientation) {
            mirrorGrid(grid);
            mirrorGrid(coordinates);

            for (int i = 0; i < 4; i++) {
                rotateGrid(grid);
                rotateGrid(coordinates);

                for (int y = 0; y < grid.length; y++) {
                    for (int x = 0; x < grid[y].length; x++) {
                        if (grid[x][y] == 1) {
                            ORIGINAL_FIRST = Pair.from(x, y);
                        }
                        if (grid[x][y] == 2) {
                            ORIGINAL_SECOND = Pair.from(x, y);
                        }
                        if (grid[x][y] == 3) {
                            ORIGINAL_THIRD = Pair.from(x, y);
                        }
                    }
                }
                if (orientationMatches(ORIGINAL_FIRST, ORIGINAL_SECOND, ORIGINAL_THIRD, TRANSFORMED_FIRST, TRANSFORMED_SECOND, TRANSFORMED_THIRD)) {
                    break;
                }
            }
        }

        int dx = TRANSFORMED_FIRST.getFirst() - ORIGINAL_FIRST.getFirst();
        int dy = TRANSFORMED_FIRST.getSecond() - ORIGINAL_FIRST.getSecond();

        for (int x = 0; x < grid.length; x++) {
            for (int y = 0; y < grid.length; y++) {
                if (grid[x][y] == TARGET_ENTRY) {
                    return String.format("%d,%d", x + dx, y + dy);
                }
            }
        }

        return "WRONG";
    }

    private static boolean orientationMatches(Pair<Integer, Integer> ORIGINAL_FIRST, Pair<Integer, Integer> ORIGINAL_SECOND, Pair<Integer, Integer> ORIGINAL_THIRD, Pair<Integer, Integer> TRANSFORMED_FIRST, Pair<Integer, Integer> TRANSFORMED_SECOND, Pair<Integer, Integer> TRANSFORMED_THIRD) {
        return (ORIGINAL_SECOND.getFirst() - ORIGINAL_FIRST.getFirst() == TRANSFORMED_SECOND.getFirst() - TRANSFORMED_FIRST.getFirst())
                && (ORIGINAL_THIRD.getFirst() - ORIGINAL_SECOND.getFirst() == TRANSFORMED_THIRD.getFirst() - TRANSFORMED_SECOND.getFirst())
                && (ORIGINAL_SECOND.getSecond() - ORIGINAL_FIRST.getSecond() == TRANSFORMED_SECOND.getSecond() - TRANSFORMED_FIRST.getSecond())
                && (ORIGINAL_THIRD.getSecond() - ORIGINAL_SECOND.getSecond() == TRANSFORMED_THIRD.getSecond() - TRANSFORMED_SECOND.getSecond());
    }

    private void mirrorGrid(int[][] grid) {
        for (int row = 0; row < grid.length; row++) {
            int left = 0;
            int right = grid[row].length - 1;
            while (left < right) {
                int temp = grid[row][left];
                grid[row][left] = grid[row][right];
                grid[row][right] = temp;
                left++;
                right--;
            }
        }
    }

    private <T, U> void mirrorGrid(Pair<T, U>[][] grid) {
        for (int row = 0; row < grid.length; row++) {
            int left = 0;
            int right = grid[row].length - 1;
            while (left < right) {
                Pair<T, U> temp = grid[row][left];
                grid[row][left] = grid[row][right];
                grid[row][right] = temp;
                left++;
                right--;
            }
        }
    }

    private void rotateGrid(int[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = i + 1; j < grid[i].length; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }

        for (int i = 0; i < grid.length; i++) {
            int left = 0;
            int right = grid[i].length - 1;
            while (left < right) {
                int temp = grid[i][left];
                grid[i][left] = grid[i][right];
                grid[i][right] = temp;
                left++;
                right--;
            }
        }

    }

    private <T, U> void rotateGrid(Pair<T, U>[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = i + 1; j < grid[i].length; j++) {
                Pair<T, U> temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }

        for (int i = 0; i < grid.length; i++) {
            int left = 0;
            int right = grid[i].length - 1;
            while (left < right) {
                Pair<T, U> temp = grid[i][left];
                grid[i][left] = grid[i][right];
                grid[i][right] = temp;
                left++;
                right--;
            }
        }

    }

    private int[][] generateGrid(Set<Integer> edges, Set<Integer> corners, Map<Integer, Set<Integer>> adjacencyList) {
        Set<Integer> placedEntries = new HashSet<>();
        placedEntries.addAll(corners);
        placedEntries.addAll(edges);
        List<Integer> firstRow = List.of();

        for (int destination : corners) {
            Set<Integer> edgesPlusDestination = new HashSet<>(edges);
            edgesPlusDestination.add(destination);
            for (int source : corners) {
                if (source == destination) continue;

                List<Integer> path = findPathWithAllowedNodes(source, destination, edgesPlusDestination, adjacencyList, new HashSet<>());

                if (!path.isEmpty()) {
                    firstRow = path.reversed();
                    corners.remove(source);
                    corners.remove(destination);
                    path.forEach(edges::remove);
                    break;
                }
            }

            if (!firstRow.isEmpty()) break;
        }

        int GRID_SIZE = firstRow.size();
        int[][] grid = new int[GRID_SIZE][GRID_SIZE];

        for (int x = 0; x < grid.length; x++) {
            grid[x][0] = firstRow.get(x);
        }

        Set<Integer> edgesPlusDestination = new HashSet<>(edges);
        Iterator<Integer> it = corners.iterator();
        int source = it.next();
        int dest = it.next();
        edgesPlusDestination.add(dest);

        List<Integer> lastRow = findPathWithAllowedNodes(source, dest, edgesPlusDestination, adjacencyList, new HashSet<>()).reversed();

        for (int x = 0; x < grid.length; x++) {
            grid[x][GRID_SIZE - 1] = lastRow.get(x);
        }

        dest = grid[GRID_SIZE - 1][GRID_SIZE - 1];
        edgesPlusDestination = new HashSet<>(edges);
        edgesPlusDestination.add(dest);
        List<Integer> rightEdge = findPathWithAllowedNodes(grid[GRID_SIZE - 1][0], dest, edgesPlusDestination, adjacencyList, new HashSet<>()).reversed();

        for (int y = 0; y < grid.length; y++) {
            grid[GRID_SIZE - 1][y] = rightEdge.get(y);
        }

        dest = grid[0][GRID_SIZE - 1];
        edgesPlusDestination = new HashSet<>(edges);
        edgesPlusDestination.add(dest);
        List<Integer> leftEdge = findPathWithAllowedNodes(grid[0][0], dest, edgesPlusDestination, adjacencyList, new HashSet<>()).reversed();

        for (int y = 0; y < grid.length; y++) {
            grid[0][y] = leftEdge.get(y);
        }

        for (int x = 1; x < GRID_SIZE - 1; x++) {
            for (int y = 1; y < GRID_SIZE - 1; y++) {
                Set<Integer> topNeighborOptions = adjacencyList.get(grid[x][y - 1]);
                Set<Integer> bottomNeighborOptions = adjacencyList.get(grid[x - 1][y]);

                int cur = topNeighborOptions.stream().filter(n -> !placedEntries.contains(n) && bottomNeighborOptions.contains(n)).toList().getFirst();
                grid[x][y] = cur;
                placedEntries.add(cur);
            }
        }
        return grid;
    }

    private Map<Integer, Set<Integer>> generateAdjacencyList(List<String> input) {
        Map<Integer, Set<Integer>> adjacencyList = new HashMap<>();

        input.forEach(line -> {
            List<String> rawNums = List.of(line.split("[^\\d\\n]"));
            int n = Integer.parseInt(rawNums.getFirst());
            List<Integer> links = rawNums.subList(1, rawNums.size()).stream().map(Integer::parseInt).toList();

            links.forEach(other -> {
                Set<Integer> otherLinks = adjacencyList.getOrDefault(other, new HashSet<>());
                otherLinks.add(n);
                adjacencyList.put(other, otherLinks);
            });

            Set<Integer> existingLinks = adjacencyList.getOrDefault(n, new HashSet<>());
            existingLinks.addAll(links);
            adjacencyList.put(n, existingLinks);
        });
        return adjacencyList;
    }

    private List<Integer> findPathWithAllowedNodes(int cur, int destination, Set<Integer> allowedNodes, Map<Integer, Set<Integer>> adjacencyList, HashSet<Integer> visited) {
        if (cur == destination) {
            return new ArrayList<>(List.of(destination));
        }

        visited.add(cur);

        Set<Integer> neighbors = adjacencyList.get(cur).stream().filter(n -> allowedNodes.contains(n) && !visited.contains(n)).collect(Collectors.toSet());

        ArrayList<Integer> path = new ArrayList<>();
        for (int neighbor : neighbors) {
            List<Integer> attempt = findPathWithAllowedNodes(neighbor, destination, allowedNodes, adjacencyList, (HashSet<Integer>) visited.clone());
            if (!attempt.isEmpty()) {
                if (path.isEmpty() || path.size() - 1 > attempt.size()) {
                    attempt.add(cur);
                    path = (ArrayList<Integer>) attempt;
                }
            }
        }

        return path;
    }
}
