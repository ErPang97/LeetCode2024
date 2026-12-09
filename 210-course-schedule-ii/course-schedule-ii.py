class Solution:
    """
    P:
        - Given: 
            - int -> numCourses -> total number of courses one has to take labeled
            from 0 to numCourse - 1
            - list of list[int] -> prerequisites
                - preprequities[i] = [a_i, b_i] -> we must take b_i first
                before taking a_i
        - Want:
            - the ordering of courses one should take to finish all the course
            - there are many possible answers, and we want to return any one of them
            - if it's impossible, return an empty array
            - list return type 
        - Constraints:
            - 1 <= numCourses <= 2000
            - 0 <= prequisites.length <= numCourses * (numCourses - 1)
            - all a_i, b_i are distinct
    E:
        - Ex. 1 is clear
        - only two courses and 0 is a prereq for 1
        so result is 0 -> 1 

        - Ex. 2 
        - 4 courses here, 
            0 -> 1 -> 2 -> 3
        
        - Ex. 3 makes sense 
    D:
        - lists of course
        - we'll want an adjacency list representation as one way to represent our graph
        - queue to perform either a classic search on
    A:
        - in order to get a proper ordering, this is effectively a topological sort
            - linear ordering of the vertices, such that any directed edge u->v,
            u appears before v in the list
            - this ensures that any course that must be taken prior to another, is taken
            first
            - the only way for this to not happen, is if there's some sort of cycle, so we'll certainly want
            to do some sort of cycle detection
        - main idea:
            - idea is to start at root nodes, and remove those from the list, 
                - as we do that, if new root nodes form, remove those and continue
                - if by the end we have removed all nodes, there are no cycles, 
                and a topological sort is possible

            - start at some root node and add that to a queue
            - peform BFS and add any nodes that are neighbors to the current 
            node
                - as we add each node, remove the edge from the previous node
                to this node
                    - if it becomes a root node as a result, add that to the 
                    queue and to the result list 

            - if after going through all possible nodes there exists still, some
            nodes in the graph
                - return an empty result list
    C:
    """
    def findOrder(self, numCourses: int, prerequisites: list[list[int]]) -> list[int]:
        from collections import deque
        
        result = []

        in_edges = [0 for i in range(numCourses)]
        adj_list = [[] for i in range(numCourses)]


        # define our graph representation
        for course, prereq in prerequisites:
            adj_list[prereq].append(course)
            in_edges[course] += 1 


        # initially, add any node with no incoming edges (root node) to the queue
        queue = deque()
        for i in range(numCourses):
            if in_edges[i] == 0:
                result.append(i) # add root nodes to the result 
                queue.append(i)
        
        while queue:
            current = queue.pop()
            current_prereqs = adj_list[current]
            
            # remove node from graph
            for prereq in current_prereqs:
                in_edges[prereq] -= 1
                if in_edges[prereq] == 0:
                    result.append(prereq)
                    queue.append(prereq)

        # if there exists a node in the graph still after removing
        # then it is not possible to create a topological ordering
        for i in range(numCourses):
            if in_edges[i] != 0:
                return []

        return result