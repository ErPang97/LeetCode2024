class Solution:
    """
    P:
        - Given an m x n matrix board containing letters 'X' and 'O'
        - Want to capture regions that are surrounded
            - Connect:
                - cell: connected to adjacent cells horizontally or vertically
                - region: connecting every 'O' cell
                - Surround(ed): if none of the 'O' cells in that region are on the 
                edge of the board; regions are completely enclosed by 'X' cells
        - Modify the 
    
    E:
        - Examples 1 make sense, the O at the bottom is on the edge, so it cannot be captured.
        - Examples 2 also makes
    D:  
        - we may want a queue/stack when navigating 
        - we also want to use a set for keeping track of visited nodes
    A:
        - we want to iterate through every node using a search algo of our choice (BFS/DFS)
        - we want to skip visited nodes when iterating and when node is equal to 'X'
        - whenever we find an 'O' node that's not visited, we want to visit it's neighboring 'O'
        nodes and continue to those neighbor's neighboring 'O' nodes and so on.
            - if we've exhausted all visited nodes in that iteration, we'll want to flip all nodes that
            were visited to 'X' in this search 
            - additionally, if we find an invaldi neighbor (out of bounds, break out of this iteration)
    C:
    """
    def solve(self, board: list[list[str]]) -> None:
        """
        Do not return anything, modify board in-place instead.
        """
        visited = set()

        for i in range(len(board)): # m
            for j in range(len(board[i])): # n
                if (i, j) in visited or board[i][j] != 'O':
                    continue # skip an 'X' node or (i, j) already seen
                stack = []
                region = []
                region.append((i, j))
                stack.append((i, j))
                surrounded = True
                while stack:
                    r, c = stack.pop()
                    directions = [
                        (r - 1, c), # north
                        (r + 1, c), # south
                        (r, c + 1), # east
                        (r, c - 1) # west
                    ]
                    for nei_r, nei_c in directions:
                        nei_r, nei_c
                        if 0 <= nei_r < len(board) and 0 <= nei_c < len(board[nei_r]):
                            if (nei_r, nei_c) not in visited and board[nei_r][nei_c] == 'O':
                                stack.append((nei_r, nei_c))
                                visited.add((nei_r, nei_c))
                                region.append((nei_r, nei_c))
                        else:
                            surrounded = False
                if surrounded:
                    for r, c in region:
                        board[r][c] = 'X'
                    





        