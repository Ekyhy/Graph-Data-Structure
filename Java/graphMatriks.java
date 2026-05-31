import java.util.*;


// ==========================================
// 1. STRUKTUR DATA GRAPH (Logika Inti)
// ==========================================
class Graph {
    // HashMap berfungsi sebagai Adjacency List
    // Key: Nama Vertex (String)
    // Value: Daftar tetangga (List of String)
    private Map<String, List<String>> adjList;

    public Graph() {
        adjList = new HashMap<>();
    }

    public boolean addVertex(String vertex) {
        if (!adjList.containsKey(vertex)) {
            adjList.put(vertex, new ArrayList<>());
            return true;
        }
        return false; // Vertex sudah ada
    }

    public boolean removeVertex(String vertex) {
        if (!adjList.containsKey(vertex)) {
            return false;
        }
        // Hapus vertex ini dari daftar tetangga vertex lain
        for (String tetangga : adjList.get(vertex)) {
            adjList.get(tetangga).remove(vertex);
        }
        // Hapus vertex dari map utama
        adjList.remove(vertex);
        return true;
    }

    public boolean addEdge(String v1, String v2) {
        if (adjList.containsKey(v1) && adjList.containsKey(v2)) {
            // Cek agar tidak duplikat
            if (!adjList.get(v1).contains(v2)) {
                adjList.get(v1).add(v2);
                adjList.get(v2).add(v1); // Karena Undirected Graph
                return true;
            }
        }
        return false;
    }

    public boolean removeEdge(String v1, String v2) {
        if (adjList.containsKey(v1) && adjList.containsKey(v2)) {
            if (adjList.get(v1).contains(v2)) {
                adjList.get(v1).remove(v2);
                adjList.get(v2).remove(v1);
                return true;
            }
        }
        return false;
    }

    public void printMatrix() {
        if (adjList.isEmpty()) {
            System.out.println("Graph kosong.");
            return;
        }

        List<String> vertices = new ArrayList<>(adjList.keySet());
        
        System.out.println("\nAdjacency Matrix:");
        System.out.print("   ");
        for (String v : vertices) {
            System.out.print(v + " ");
        }
        System.out.println();

        for (String i : vertices) {
            System.out.print(i + " [");
            for (String j : vertices) {
                if (adjList.get(i).contains(j)) {
                    System.out.print("1 ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println("]");
        }
    }

    public List<String> dfs(String start) {
        if (!adjList.containsKey(start)) return null;
        
        List<String> result = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        dfsHelper(start, visited, result);
        return result;
    }

    // Fungsi rekursif bantuan untuk DFS
    private void dfsHelper(String vertex, Set<String> visited, List<String> result) {
        visited.add(vertex);
        result.add(vertex);

        for (String tetangga : adjList.get(vertex)) {
            if (!visited.contains(tetangga)) {
                dfsHelper(tetangga, visited, result);
            }
        }
    }

    public List<String> bfs(String start) {
        if (!adjList.containsKey(start)) return null;

        List<String> result = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>(); // Queue menggunakan LinkedList di Java

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll(); // Ambil dan hapus elemen paling depan
            result.add(current);

            for (String tetangga : adjList.get(current)) {
                if (!visited.contains(tetangga)) {
                    visited.add(tetangga);
                    queue.add(tetangga); // Masukkan ke belakang antrean
                }
            }
        }
        return result;
    }
}

// ==========================================
// 2. MENU INTERAKTIF KONSOL
// ==========================================
public class graphMatriks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Graph g = new Graph();
        boolean running = true;

        while (running) {
            System.out.println("\n=== MENU GRAPH ===");
            System.out.println("1. Tambah Vertex");
            System.out.println("2. Hapus Vertex");
            System.out.println("3. Tambah Edge");
            System.out.println("4. Hapus Edge");
            System.out.println("5. Tampilkan Graph (Matrix)");
            System.out.println("6. Traversal DFS");
            System.out.println("7. Traversal BFS");
            System.out.println("8. Quit");
            System.out.print("Pilih menu (1-8): ");
            
            String pilihan = scanner.nextLine();

            switch (pilihan) {
                case "1":
                    System.out.print("Masukkan nama Vertex: ");
                    String vAdd = scanner.nextLine();
                    if (g.addVertex(vAdd)) System.out.println("Vertex " + vAdd + " ditambahkan.");
                    else System.out.println("Vertex sudah ada.");
                    break;

                case "2":
                    System.out.print("Masukkan nama Vertex yang dihapus: ");
                    String vDel = scanner.nextLine();
                    if (g.removeVertex(vDel)) System.out.println("Vertex " + vDel + " dihapus.");
                    else System.out.println("Vertex tidak ditemukan.");
                    break;

                case "3":
                    System.out.print("Dari Vertex: ");
                    String eFrom = scanner.nextLine();
                    System.out.print("Ke Vertex: ");
                    String eTo = scanner.nextLine();
                    if (g.addEdge(eFrom, eTo)) System.out.println("Edge ditambahkan.");
                    else System.out.println("Gagal menambah Edge.");
                    break;

                case "4":
                    System.out.print("Dari Vertex: ");
                    String eDelFrom = scanner.nextLine();
                    System.out.print("Ke Vertex: ");
                    String eDelTo = scanner.nextLine();
                    if (g.removeEdge(eDelFrom, eDelTo)) System.out.println("Edge dihapus.");
                    else System.out.println("Gagal menghapus Edge.");
                    break;

                case "5":
                    g.printMatrix();
                    break;

                case "6":
                    System.out.print("Mulai DFS dari Vertex: ");
                    String dfsStart = scanner.nextLine();
                    List<String> dfsResult = g.dfs(dfsStart);
                    if (dfsResult != null) {
                        System.out.println("Jalur DFS: " + String.join(" -> ", dfsResult));
                    } else {
                        System.out.println("Vertex tidak ditemukan.");
                    }
                    break;

                case "7":
                    System.out.print("Mulai BFS dari Vertex: ");
                    String bfsStart = scanner.nextLine();
                    List<String> bfsResult = g.bfs(bfsStart);
                    if (bfsResult != null) {
                        System.out.println("Jalur BFS: " + String.join(" -> ", bfsResult));
                    } else {
                        System.out.println("Vertex tidak ditemukan.");
                    }
                    break;

                case "8":
                    System.out.println("Keluar dari program...");
                    running = false;
                    break;

                default:
                    System.out.println("Pilihan tidak valid. Masukkan angka 1-8.");
            }
        }
        scanner.close();
    }
}