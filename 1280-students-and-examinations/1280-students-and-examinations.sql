# Write your MySQL query statement below
SELECT DISTINCT s.student_id, s.student_name, sub.subject_name, COUNT(e.subject_name) OVER(
PARTITION BY s.student_id,sub.subject_name) AS attended_exams
FROM Students s CROSS JOIN Subjects sub
LEFT JOIN Examinations e
ON s.student_id=e.student_id 
AND sub.subject_name=e.subject_name
ORDER BY s.student_id ASC,
         sub.subject_name ASC;
