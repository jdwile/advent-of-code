package aoc.days;

import aoc.Day;
import aoc.util.Pair;
import lombok.Getter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import com.microsoft.z3.*;

public class Day07 implements Day {
    Pattern ABSOLUTE_PATTERN = Pattern.compile("^(\\w+) is at (\\d+),(\\d+)$");
    Pattern BETWEEN_PATTERN = Pattern.compile("^(\\w+) is between (\\w+) and (\\w+)$");
    Pattern RELATIVE_PATTERN = Pattern.compile("^(\\w+) is ([+-]*\\d+),([+-]*\\d+) from (\\w+)$");

    @Override
    public String part1(List<String> input) {
        List<Location> locations = getAndReduceLocations(input, false);

        Location shovel = locations.stream().filter(loc -> loc.getLocation().equals("SHOVEL")).toList().getFirst();

        return shovel.getCoords().getFirst() + "," + shovel.getCoords().getSecond();
    }

    @Override
    public String part2(List<String> input) {
        List<Location> locations = getAndReduceLocations(input, true);

        Location X = locations.stream().filter(loc -> loc.getLocation().equals("X")).toList().getFirst();

        return X.getCoords().getFirst() + "," + X.getCoords().getSecond();
    }

    private List<Location> getAndReduceLocations(List<String> input, boolean shouldSolveSystemOfEquations) {
        List<Location> locations = new ArrayList<>();
        List<BetweenLocation> betweenLocations = new ArrayList<>();
        List<RelativeLocation> relativeLocations = new ArrayList<>();

        for (String line : input) {
            if (ABSOLUTE_PATTERN.matcher(line).matches()) {
                Matcher m = ABSOLUTE_PATTERN.matcher(line);
                m.find();
                locations.add(new Location(m.group(1), Pair.from(Integer.parseInt(m.group(2)), Integer.parseInt(m.group(3)))));
            } else if (BETWEEN_PATTERN.matcher(line).matches()) {
                Matcher m = BETWEEN_PATTERN.matcher(line);
                m.find();
                betweenLocations.add(new BetweenLocation(m.group(1), m.group(2), m.group(3)));
            } else if (RELATIVE_PATTERN.matcher(line).matches()) {
                Matcher m = RELATIVE_PATTERN.matcher(line);
                m.find();
                relativeLocations.add(new RelativeLocation(m.group(1), Pair.from(Integer.parseInt(m.group(2)), Integer.parseInt(m.group(3))), m.group(4)));
            } else {
                System.out.printf("Didn't match any patterns:\t%s\n", line);
            }
        }

        boolean changed = true;
        while (changed) {
            changed = false;
            for (RelativeLocation rel : relativeLocations) {
                if (locations.stream().anyMatch(loc -> loc.getLocation().equals(rel.getSubject()))) {
                    Location existingLoc = locations.stream().filter(loc -> loc.getLocation().equals(rel.getSubject())).toList().getFirst();

                    locations.add(new Location(
                            rel.getLocation(),
                            Pair.from(
                                    existingLoc.getCoords().getFirst() + rel.getOffset().getFirst(),
                                    existingLoc.getCoords().getSecond() + rel.getOffset().getSecond()
                            )
                    ));
                    relativeLocations.remove(rel);
                    changed = true;
                    break;
                }
                if (locations.stream().anyMatch(loc -> loc.getLocation().equals(rel.getLocation()))) {
                    Location existingLoc = locations.stream().filter(loc -> loc.getLocation().equals(rel.getLocation())).toList().getFirst();

                    locations.add(new Location(
                            rel.getSubject(),
                            Pair.from(
                                    existingLoc.getCoords().getFirst() - rel.getOffset().getFirst(),
                                    existingLoc.getCoords().getSecond() - rel.getOffset().getSecond()
                            )
                    ));
                    relativeLocations.remove(rel);
                    changed = true;
                    break;
                }
            }

            for (BetweenLocation bet : betweenLocations) {
                if (Stream.of(bet.getBetweenFirst(), bet.getBetweenSecond()).allMatch(b -> locations.stream().anyMatch(l -> l.getLocation().equals(b)))) {
                    Location loc1 = locations.stream().filter(loc -> loc.getLocation().equals(bet.getBetweenFirst())).toList().getFirst();
                    Location loc2 = locations.stream().filter(loc -> loc.getLocation().equals(bet.getBetweenSecond())).toList().getFirst();

                    locations.add(new Location(
                            bet.getLocation(),
                            Pair.from(
                                    (loc1.getCoords().getFirst() + loc2.getCoords().getFirst()) / 2,
                                    (loc1.getCoords().getSecond() + loc2.getCoords().getSecond()) / 2
                            )
                    ));
                    betweenLocations.remove(bet);
                    changed = true;
                    break;
                }
            }

            if (shouldSolveSystemOfEquations && !changed) {
                try (Context ctx = new Context()) {
                    Map<String, Point> pointMap = new HashMap<>();
                    for (Location loc : locations) {
                        Point point = new Point(ctx, loc.getLocation());
                        pointMap.put(loc.getLocation(), point);
                    }

                    for (BetweenLocation bet : betweenLocations) {
                        if (!pointMap.containsKey(bet.getLocation())) {
                            Point point = new Point(ctx, bet.getLocation());
                            pointMap.put(bet.getLocation(), point);
                        }
                        if (!pointMap.containsKey(bet.getBetweenFirst())) {
                            Point point = new Point(ctx, bet.getBetweenFirst());
                            pointMap.put(bet.getBetweenFirst(), point);
                        }
                        if (!pointMap.containsKey(bet.getBetweenSecond())) {
                            Point point = new Point(ctx, bet.getBetweenSecond());
                            pointMap.put(bet.getBetweenSecond(), point);
                        }
                    }

                    for (RelativeLocation rel : relativeLocations) {
                        if (!pointMap.containsKey(rel.getLocation())) {
                            Point point = new Point(ctx, rel.getLocation());
                            pointMap.put(rel.getLocation(), point);
                        }
                        if (!pointMap.containsKey(rel.getSubject())) {
                            Point point = new Point(ctx, rel.getSubject());
                            pointMap.put(rel.getSubject(), point);
                        }
                    }

                    Goal goal = ctx.mkGoal(true, false, false);
                    for (Location location : locations) {
                        Point pnt = pointMap.get(location.getLocation());
                        goal.add(
                                ctx.mkEq(pnt.x, ctx.mkReal(location.getCoords().getFirst())),
                                ctx.mkEq(pnt.y, ctx.mkReal(location.getCoords().getSecond()))
                        );
                    }
                    int count = 1;
                    for (BetweenLocation bet : betweenLocations) {
                        Point loc = pointMap.get(bet.getLocation());
                        Point betFirst = pointMap.get(bet.getBetweenFirst());
                        Point betSecond = pointMap.get(bet.getBetweenSecond());

                        goal.add(isBetween(ctx, loc, betFirst, betSecond, "t" + count));
                        count++;
                    }

                    for (RelativeLocation rel : relativeLocations) {
                        Point loc = pointMap.get(rel.getLocation());
                        Point subject = pointMap.get(rel.getSubject());

                        goal.add(isOffsetFrom(ctx, loc, subject, rel.getOffset().getFirst(), rel.getOffset().getSecond()));
                    }

                    Tactic reduce = ctx.andThen(
                            ctx.mkTactic("simplify"),
                            ctx.mkTactic("propagate-values"),
                            ctx.mkTactic("solve-eqs"),
                            ctx.mkTactic("simplify")
                    );

                    ApplyResult applyResult = reduce.apply(goal);

                    Solver solver = ctx.mkSolver("QF_NRA");

                    for (Goal subgoal : applyResult.getSubgoals()) {
                        solver.reset();
                        solver.add(subgoal.getFormulas());

                        if (solver.check() == Status.SATISFIABLE) {
                            Model reducedModel = solver.getModel();

                            Model fullModel = subgoal.convertModel(reducedModel);

                            System.out.println("Solution found:");
                            for (Point p : pointMap.values()) {
                                // 'true' enables model completion (assigns 0 to unconstrained vars)
                                Expr<?> xVal = fullModel.evaluate(p.x, true);
                                Expr<?> yVal = fullModel.evaluate(p.y, true);
//                                System.out.printf("%s: (%s, %s)\n", p.name, xVal, yVal);
                                if (toInt(xVal) != 0 && toInt(yVal) != 0) {
                                    if (locations.stream().noneMatch(l -> l.getLocation().equals(p.name))) {
                                        locations.add(new Location(
                                                p.name,
                                                Pair.from(
                                                        toInt(xVal),
                                                        toInt(yVal)
                                                )
                                        ));



                                        changed = true;
                                    }
                                }
                            }
                            break; // Stop after finding the first valid subgoal solution
                        }
                    }
                }
            }
        }

//        for (BetweenLocation bet : betweenLocations) {
//            if (Stream.of(bet.getBetweenFirst(), bet.getBetweenSecond()).anyMatch(b -> locations.stream().anyMatch(l -> l.getLocation().equals(b)))) {
//                if (Stream.of(bet.getBetweenFirst(), bet.getBetweenSecond()).anyMatch(b -> relativeLocations.stream().anyMatch(l -> l.getLocation().equals(b)))) {
//                System.out.println(bet);
//                }
//            }
//        }

        System.out.println(locations.size());
        System.out.printf("Betweens: %d\tRelatives: %d\n", betweenLocations.size(), relativeLocations.size());

        return locations;
    }

    class Point {
        final RealExpr x, y;
        final String name;

        public Point(Context ctx, String name) {
            this.x = ctx.mkRealConst(name + "_x");
            this.y = ctx.mkRealConst(name + "_y");
            this.name = name;
        }
    }

    public int toInt(Expr<?> val) {
        if (val instanceof RatNum) {
            RatNum rat = (RatNum) val;
            long num = rat.getNumerator().getInt64();
            long den = rat.getDenominator().getInt64();
            return (int) (num / den);
        } else if (val instanceof IntNum) {
            return ((IntNum) val).getInt();
        } else if (val instanceof AlgebraicNum) {
            RatNum approx = ((AlgebraicNum) val).toLower(10);
            return (int) Math.round((double) approx.getNumerator().getInt64() / approx.getDenominator().getInt64());
        }
        throw new IllegalArgumentException("Cannot convert Z3 expression to int: " + val);
    }

    static BoolExpr isBetween(Context ctx, Point p, Point q, Point r, String tName) {
        RealExpr t = ctx.mkRealConst(tName);

        BoolExpr tBounds = ctx.mkAnd(
                ctx.mkGt(t, ctx.mkReal(0)),
                ctx.mkLt(t, ctx.mkReal(1))
        );

        // p.x = q.x + t * (r.x - q.x)
        ArithExpr<?> dx = ctx.mkSub(r.x, q.x);
        BoolExpr eqX = ctx.mkEq(p.x, ctx.mkAdd(q.x, ctx.mkMul(t, dx)));

        // p.y = q.y + t * (r.y - q.y)
        ArithExpr<?> dy = ctx.mkSub(r.y, q.y);
        BoolExpr eqY = ctx.mkEq(p.y, ctx.mkAdd(q.y, ctx.mkMul(t, dy)));

        return ctx.mkAnd(tBounds, eqX, eqY);
    }

    static BoolExpr isOffsetFrom(Context ctx, Point p, Point q, int dx, int dy) {
        BoolExpr eqX = ctx.mkEq(p.x, ctx.mkAdd(q.x, ctx.mkReal(String.valueOf(dx))));
        BoolExpr eqY = ctx.mkEq(p.y, ctx.mkAdd(q.y, ctx.mkReal(String.valueOf(dy))));
        return ctx.mkAnd(eqX, eqY);
    }

    @Getter
    @ToString
    class Location {
        String location;
        Pair<Integer, Integer> coords;

        public Location(String location, Pair<Integer, Integer> coords) {
            this.location = location;
            this.coords = coords;
        }
    }

    @Getter
    @ToString
    class RelativeLocation {
        String location;
        Pair<Integer, Integer> offset;
        String subject;

        public RelativeLocation(String location, Pair<Integer, Integer> offset, String subject) {
            this.location = location;
            this.offset = offset;
            this.subject = subject;
        }
    }

    @Getter
    @ToString
    class BetweenLocation {
        String location;
        String betweenFirst;
        String betweenSecond;

        public BetweenLocation(String location, String betweenFirst, String betweenSecond) {
            this.location = location;
            this.betweenFirst = betweenFirst;
            this.betweenSecond = betweenSecond;
        }
    }
}
