class Solution:
    """
    P:
        Given:
            grid -> a list of list of strings, representing an m x n 2D binary grid
                A map of '1's' and '0's'; '1's' -> land, '0's' are water
        
        Want:
            An int -> number of islands
                An island is surrounded by water and is formed by connecting
                Adjacent lands horizontally or vertically
            All 4 edges of the grid are surrounded by water
        
    E:
        The examples are relatively clear.
    
    D:
        We may want to define an adjacency list representation of this grid
        We may want to use a Set to keep track of visited nodes
        We may want to use a queue/stack for navigating the grid
    A:
        visited = set()
        num_islands
        start at 0,0 but iterate through all nodes i, j in grid 
            if val at i, j == 0 or node in visited:
                skip 
            queue = [(i, j)]
            while queue
                add i,j to visited
                and add nodes, n, s, e, w of this location
                that are not 0
            num_islands += 1        
    C: 
    """
    def numIslands(self, grid: List[List[str]]) -> int:
        num_islands = 0
        visited = set()
        for i in range(len(grid)):
            for j in range(len(grid[i])):

                if grid[i][j] == "0" or (i, j) in visited:
                    continue # skip visited land
                stack = [(i, j)]
                visited.add((i, j))
                while stack:
                    current = stack.pop()
                    r, c = current
                    directions = [
                        (r - 1, c), # north
                        (r + 1, c), # south
                        (r, c + 1), # east 
                        (r, c - 1) # west
                    ]
                    visited.add(current)
                    # add the four directions
                    for direction in directions:
                        # ensure is a valid location
                        if  0 <= direction[0] < len(grid) and 0 <= direction[1] < len(grid[i]):
                            val = grid[direction[0]][direction[1]] 
                            if direction not in visited and val == "1":
                                stack.append(direction)
                # if we already went through all possible connected points, we found an island
                num_islands += 1
        return num_islands
        