# Write your MySQL query statement below
WITH varun AS(
    SELECT count(student) AS num , class
    FROM Courses 
    GROUP BY class
)
SELECT class FROM varun
WHERE num>=5;