package Week_12;
import java.util.Scanner;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Dijkstra {

    public static void dijkstra(int[][] graph, int source) {
        int count = graph.length;
        boolean[] visitedVertex = new boolean[count];
        int[] distance = new int[count];
        int[] P = new int[count]; // Mảng P lưu đỉnh đi trước (vết đường đi)

        for (int i = 0; i < count; i++) {
            visitedVertex[i] = false;
            distance[i] = Integer.MAX_VALUE;
            P[i] = -1; // Khởi tạo chưa có đỉnh đi trước
        }

        distance[source] = 0;

        for (int i = 0; i < count; i++) {
            int u = findMinDistance(distance, visitedVertex);
            if (u == -1) break;

            visitedVertex[u] = true;

            for (int v = 0; v < count; v++) {
                if (!visitedVertex[v] && graph[u][v] != 0 && (distance[u] + graph[u][v] < distance[v])) {
                    distance[v] = distance[u] + graph[u][v];
                    P[v] = u; // Ghi nhận đỉnh u là đỉnh đi trước của v
                }
            }
        }

        // In ra mảng P (nếu bạn cần kiểm tra giá trị mảng vết)
        System.out.print("\nMảng vết P: ");
        for (int i = 0; i < count; i++) {
            System.out.print(P[i] + " ");
        }
        System.out.println();

        // In kết quả khoảng cách và chuỗi đường đi
        System.out.println("\n--- KẾT QUẢ & VẾT ĐƯỜNG ĐI ---");
        for (int i = 0; i < count; i++) {
            if (distance[i] == Integer.MAX_VALUE) {
                System.out.println(String.format("Từ %d đến %d: Không có đường đi", source, i));
            } else {
                String path = getPath(P, source, i);
                System.out.println(String.format("Từ %d đến %d (Chi phí: %d): %s", source, i, distance[i], path));
            }
        }
    }

    // Hàm truy ngược mảng P để tạo chuỗi đường đi
    private static String getPath(int[] P, int source, int target) {
        List<Integer> pathList = new ArrayList<>();
        int current = target;

        // Lần ngược từ đỉnh đích về đỉnh nguồn thông qua mảng P
        while (current != -1) {
            pathList.add(current);
            if (current == source) break;
            current = P[current];
        }

        // Đảo ngược danh sách để có thứ tự từ nguồn -> đích
        Collections.reverse(pathList);

        // Nối các đỉnh thành chuỗi "0 -> 2 -> 1"
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < pathList.size(); i++) {
            sb.append(pathList.get(i));
            if (i < pathList.size() - 1) {
                sb.append(" -> ");
            }
        }
        return sb.toString();
    }

    private static int findMinDistance(int[] distance, boolean[] visitedVertex) {
        int minDistance = Integer.MAX_VALUE;
        int minDistanceVertex = -1;
        for (int i = 0; i < distance.length; i++) {
            if (!visitedVertex[i] && distance[i] < minDistance) {
                minDistance = distance[i];
                minDistanceVertex = i;
            }
        }
        return minDistanceVertex;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số lượng đỉnh của đồ thị: ");
        int n = scanner.nextInt();

        int[][] graph = new int[n][n];
        System.out.println("Nhập ma trận trọng số (" + n + "x" + n + "):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                graph[i][j] = scanner.nextInt();
            }
        }

        System.out.print("Nhập đỉnh bắt đầu (từ 0 đến " + (n - 1) + "): ");
        int source = scanner.nextInt();

        if (source < 0 || source >= n) {
            System.out.println("Đỉnh bắt đầu không hợp lệ!");
        } else {
            dijkstra(graph, source);
        }

        scanner.close();
    }
}