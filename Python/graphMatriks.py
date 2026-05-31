class Graph: 
    # stk_data = Struktur Data
    def __init__(self):
        self.stk_data = {}
    
    def tambah_vertex(self, vertex): 
        if vertex not in self.stk_data:
            self.stk_data[vertex] = []
            return True
        return False
    
    def hapus_vertex(self, vertex):
        if vertex in self.stk_data:

            for tetangga in self.stk_data[vertex]:
                self.stk_data[tetangga].remove(vertex)
            
            del self.stk_data[vertex]
            return True
        return False
    
    # ver = vertex
    def tambah_edge(self, ver1, ver2):
        if ver1 in self.stk_data and ver2 in self.stk_data:
            if ver2 not in self.stk_data[ver1]:
                self.stk_data[ver1].append(ver2)
                self.stk_data[ver2].append(ver1)
                return True
        return False
        
    def hapus_edge(self, ver1, ver2):
        if ver1 in self.stk_data and ver2 in self.stk_data:
            if ver2 in self.stk_data[ver1]:
                self.stk_data[ver1].remove(ver2)
                self.stk_data[ver2].remove(ver1)
                return True
            return False
        
    def show_matrix(self):
        verices = list(self.stk_data.keys())
        if not verices:
            print("Graph is empty")
            return
        
        print("\n Matriks: ")
        print("  "," ".join(verices))
        for i in verices:
            baris = [i, "["]
            for j in verices:
                if j in self.stk_data[i]:
                    baris.append("1")
            else :
                baris.append("0")
            baris.append("]")
            print(" ".join(baris))

    def dfs(self, start, visited=None, result=None):
        if visited is None:
            visited = set()
            result = []
            
        if start not in self.stk_data:
            return None
        
        visited.add(start)
        result.append(start)

        for tetangga in self.stk_data[start]:
            if tetangga not in visited:
                self.dfs(tetangga, visited, result)
        return result
    
    def bfs(self, start):
        if start not in self.stk_data:
            return None
        
        visited = set()
        visited.add(start)
        queue = [start]
        result = []

        while queue:
            current = queue.pop(0)
            result.append(current)

            for tetangga in self.stk_data[current]:
                if tetangga not in visited:
                    visited.add(tetangga)
                    queue.append(tetangga)
        return result

