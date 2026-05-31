# ==========================================
# MENU INTERAKTIF KONSOL
# ==========================================
from graphMatriks import Graph

def main():
    g = Graph()
    
    while True:
        print("\n=== MENU GRAPH ===")
        print("1. Tambah Vertex")
        print("2. Hapus Vertex")
        print("3. Tambah Edge")
        print("4. Hapus Edge")
        print("5. Tampilkan Graph (Matrix)")
        print("6. Traversal DFS")
        print("7. Traversal BFS")
        print("8. Quit")
        
        pilihan = input("Pilih menu (1-8): ")
        
        if pilihan == '1':
            v = input("Masukkan nama Vertex: ")
            if g.tambah_vertex(v): print(f"Vertex {v} ditambahkan.")
            else: print("Vertex sudah ada.")
            
        elif pilihan == '2':
            v = input("Masukkan nama Vertex yang akan dihapus: ")
            if g.hapus_vertex(v): print(f"Vertex {v} dihapus.")
            else: print("Vertex tidak ditemukan.")
            
        elif pilihan == '3':
            ver1 = input("Dari Vertex: ")
            ver2 = input("Ke Vertex: ")
            if g.tambah_edge(ver1, ver2): print("Edge ditambahkan.")
            else: print("Gagal menambah Edge.")
            
        elif pilihan == '4':
            ver1 = input("Dari Vertex: ")
            ver2 = input("Ke Vertex: ")
            if g.hapus_edge(ver1, ver2): print("Edge dihapus.")
            else: print("Gagal menghapus Edge.")
            
        elif pilihan == '5':
            g.show_matrix()
            
        elif pilihan == '6':
            start = input("Mulai DFS dari Vertex: ")
            hasil = g.dfs(start)
            if hasil: print("Jalur DFS:", " -> ".join(hasil))
            else: print("Vertex tidak ditemukan.")
            
        elif pilihan == '7':
            start = input("Mulai BFS dari Vertex: ")
            hasil = g.bfs(start)
            if hasil: print("Jalur BFS:", " -> ".join(hasil))
            else: print("Vertex tidak ditemukan.")
            
        elif pilihan == '8':
            print("Keluar dari program...")
            break
        else:
            print("Pilihan tidak valid.")

if __name__ == "__main__":
    main()