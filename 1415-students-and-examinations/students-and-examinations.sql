# Write your MySQL query statement below
/**
Given:
    - a table Students with cols
        - student_id - int -> ID of the student (PK)
        - student_name - varchar -> name

    - a table Subjecst with cols
        - subject_name - varchar (PK) -> name of a subject
    
    - a table Examinatons with cols
        - student_id -> int 
        - subject_name -> varchar 
        - each student from Students takes every course in Subjects
            - if a student is listed here, they attended the corresponding
            subject
            - also told, this can contain duplicate rows!

Want:
    - find the number of times each student attended each exam
Approach:
    - right away, thinking we'll use a COUNT aggregation to count
    Grouping by student_name and subject_name
    - we'll want to join students, to examinations on student_id
    keeping all student_id's (LEFT or RIGHT JOIN depending on order)
    - we'll also want to join subjects and examinations on subject_name
    - ADDENDUM: however, in order to keep track of examinations that a student DID not
    attend...
        - can we use some conditional to set that count of attended exams to 0?
        -- what if we pair every student with a subject? using a cross join instead
        - then, we join examinations (LEFT JOIN) and COUNT (when ex.subject_name == su.subject_name?)
*/

-- simply aggregation query
-- SELECT student_id, subject_name, COUNT(*) AS attended_exams
-- FROM Examinations
-- GROUP BY student_id, subject_name;

-- SELECT * FROM
-- Students
-- CROSS JOIN Subjects;

SELECT st.student_id, st.student_name, su.subject_name, COUNT(ex.subject_name = su.subject_name) AS attended_exams
FROM Students st
CROSS JOIN Subjects su
LEFT JOIN Examinations ex
ON st.student_id = ex.student_id
    AND ex.subject_name = su.subject_name
GROUP BY st.student_id, st.student_name, su.subject_name
ORDER BY st.student_id, su.subject_name;