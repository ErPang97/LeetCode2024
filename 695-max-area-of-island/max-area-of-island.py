class Solution:
    """
    P:
        Given 
            An m-by-n matrix called grid represented as a list of list of int
            - an island on this grid is represented as a group of '1's' connected
            4-directionally (horizontally or vertically)
            - assume all four edges of grid are surrounded by water
            - the area of an island is the number of cells with a value '1' in the island
        
        Want:
            -  the Max area of an island on the grid, or 0 if no such island exists

    E:
        Example 1 is pretty clear given the existing islands
    
    D:
        We may want to use a queue or stack for navigating the graph
        We'll also want a Set() to keep track of visited nodes

    A:
        - Should be similar to number of islands, but rather than aggregating
        island count, we update max size of island

        visited = set()
        max_area = 0
        for i, j in grid coordinates:
            val = grid[i][j]
            if val != 1 or (i, j) in visited:
                skip cell
            stack = [(i, j)]
            current_area = 0
            while stack not empty
                current = stack.pop
                current_area += 1
                directions = [
                    north, south, east, west
                ]
                for direction in directions:
                    if valid spot and val at direction is 1 and not in visited:
                        stack.append(direction)
            max_area = max(current_area, max_area) 
        return max_area
    C:
    """
    def maxAreaOfIsland(self, grid: list[list[int]]) -> int:
        visited = set()
        max_area = 0
        for i in range(len(grid)):
            for j in range(len(grid[i])):
                if (i, j) in visited or grid[i][j] == 0:
                    continue # skip visited location as we have already seen this island or if water
                stack = [(i, j)]
                visited.add((i, j))
                current_area = 0
                while stack:
                    r, c = stack.pop()
                    current_area += 1
                    directions = [
                        (r - 1, c), # north
                        (r + 1, c), # south
                        (r, c + 1), # east
                        (r, c - 1), # west
                    ]

                    for direction in directions:
                        if 0 <= direction[0] < len(grid) and 0 <= direction[1] < len(grid[i]):
                            val = grid[direction[0]][direction[1]]
                            if direction not in visited and val == 1:
                                stack.append(direction)
                                visited.add(direction)
                max_area = max(max_area, current_area)
        return max_area