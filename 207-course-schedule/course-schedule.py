class Solution:


    """
    P:
        - Given:
            - a total numCourses -> int
            - a list of list of ints called prerequisites 
                - prerequsites[i] = [a_i, b_i]
                    - b_i is a course that you have to take
                    before a_i
        
        - Want:
            - return true if you can finish all courses
            - false otherwise

        - Constriants:
            - 1 <= numCourses <= 2000
            - 0 <= prerequisites.length <= 5000
            - prerequisites[i].length <= 5000
            - prerequisites[i].length == 2
            - 0 <= a_i, b_i < numCourses -> the courses are indexed from 0 
            - prerequisites[i] are unique
    E:
        - Examples make sense
    D:
        - we may consider using a graph representation of some sort
        so an adjacency list or another variant to handle this
        - perhaps a map to list of prerequisites
    A:  
        - convert the given list into a Directed graph of some sort, linking
        from the prerequisite to the course. 
        - the idea here is, if we find a cycle of some sort, then it is impossible
        - an edge represents a prerequisite connections, so cycles mean we cannot take specific courses
        due to impossible requirements
    C:

    """
    def canFinish(self, numCourses: int, prerequisites: list[list[int]]) -> bool:
        from collections import deque

        adj_map = {}
        visited = set()
        top_sort = []
        num_in_edges = [0 for i in range(numCourses)]
        queue = deque()


        # create the adjacency list representation
        for course, prereq in prerequisites:
            if prereq in adj_map:
                adj_map[prereq].append(course)
            else:
                adj_map[prereq] = [course]
            num_in_edges[course] += 1 # increment incoming edge count

        # iterate through the graph, and perform Kahn's algorithm
        for i in range(numCourses):
            if num_in_edges[i] == 0:
                queue.append(i)
        if len(queue) == 0:
            return False # immediate cycle detection


        while queue:
            current = queue.popleft()
            if current not in adj_map:
                continue # no course has this as a prereq
            for course in adj_map.get(current):
                # decrement the incoming edges count
                num_in_edges[course] -= 1
                if num_in_edges[course] == 0:
                    queue.append(course)


        # if there exists some nodes, with no non-zero in-edges even after removal, cycle detected
        for num in num_in_edges:
            if num > 0:
                return False
        return True

        return True