import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

/**
 * Решение задачи минимальной стоимости максимального потока
 * (min-cost max-flow) с помощью алгоритма на основе SPFA.
 *
 * Узлы нумеруются от 0 до n-1. Для каждой дуги создаётся
 * обратная дуга с отрицательной стоимостью.
 */
public class MinCostMaxFlowSolver {

    private static final int INF = 1_000_000_000;

    public static class Edge {
        public final int to;      // куда ведёт ребро
        public final int rev;     // индекс обратного ребра в списке смежности вершины "to"
        public int capacity;      // текущая остаточная пропускная способность
        public final int originalCapacity; // начальная пропускная способность (для восстановления потока)
        public final double cost; // стоимость на единицу потока

        public Edge(int to, int rev, int capacity, double cost) {
            this.to = to;
            this.rev = rev;
            this.capacity = capacity;
            this.originalCapacity = capacity;
            this.cost = cost;
        }
    }

    public static class Result {
        public final int flow;     // суммарный поток
        public final double cost;  // общая стоимость

        public Result(int flow, double cost) {
            this.flow = flow;
            this.cost = cost;
        }
    }

    private final int n;
    private final List<Edge>[] graph;

    @SuppressWarnings("unchecked")
    public MinCostMaxFlowSolver(int n) {
        this.n = n;
        this.graph = new List[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
    }

    /**
     * Добавить ориентированное ребро (from -> to) с заданной
     * пропускной способностью и стоимостью.
     *
     * Возвращает прямое ребро, чтобы потом можно было считать
     * по нему величину потока (originalCapacity - capacity).
     */
    public Edge addEdge(int from, int to, int capacity, double cost) {
        Edge forward = new Edge(to, graph[to].size(), capacity, cost);
        Edge backward = new Edge(from, graph[from].size(), 0, -cost);
        graph[from].add(forward);
        graph[to].add(backward);
        return forward;
    }

    public List<Edge> getEdges(int v) {
        return graph[v];
    }

    /**
     * Находит поток максимальной величины (не больше maxFlow) минимальной стоимости
     * из s в t. Предполагается, что все стоимости конечны.
     */
    public Result minCostMaxFlow(int s, int t, int maxFlow) {
        int flow = 0;
        double cost = 0.0;

        double[] dist = new double[n];
        int[] prevVertex = new int[n];
        int[] prevEdgeIndex = new int[n];
        boolean[] inQueue = new boolean[n];

        while (flow < maxFlow) {
            Arrays.fill(dist, Double.POSITIVE_INFINITY);
            Arrays.fill(prevVertex, -1);
            Arrays.fill(prevEdgeIndex, -1);
            Arrays.fill(inQueue, false);

            dist[s] = 0.0;
            Deque<Integer> queue = new ArrayDeque<>();
            queue.add(s);
            inQueue[s] = true;

            // SPFA: поиск кратчайшего пути по стоимости
            while (!queue.isEmpty()) {
                int v = queue.pollFirst();
                inQueue[v] = false;

                List<Edge> edges = graph[v];
                for (int i = 0; i < edges.size(); i++) {
                    Edge e = edges.get(i);
                    if (e.capacity <= 0) {
                        continue;
                    }
                    double ndist = dist[v] + e.cost;
                    if (ndist < dist[e.to] - 1e-9) {
                        dist[e.to] = ndist;
                        prevVertex[e.to] = v;
                        prevEdgeIndex[e.to] = i;
                        if (!inQueue[e.to]) {
                            queue.addLast(e.to);
                            inQueue[e.to] = true;
                        }
                    }
                }
            }

            if (Double.isInfinite(dist[t])) {
                // Нет пути, по которому можно увеличить поток
                break;
            }

            // Находим наименьшую остаточную пропускную способность на пути
            int addFlow = maxFlow - flow;
            int v = t;
            while (v != s) {
                int pv = prevVertex[v];
                int ei = prevEdgeIndex[v];
                Edge e = graph[pv].get(ei);
                addFlow = Math.min(addFlow, e.capacity);
                v = pv;
            }

            // Обновляем остаточные пропускные способности
            flow += addFlow;
            cost += dist[t] * addFlow;

            v = t;
            while (v != s) {
                int pv = prevVertex[v];
                int ei = prevEdgeIndex[v];
                Edge e = graph[pv].get(ei);
                e.capacity -= addFlow;
                Edge rev = graph[e.to].get(e.rev);
                rev.capacity += addFlow;
                v = pv;
            }
        }

        return new Result(flow, cost);
    }
}
