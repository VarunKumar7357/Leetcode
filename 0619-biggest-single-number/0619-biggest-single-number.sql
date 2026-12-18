# Write your MySQL query statement below
WITH varun AS(
    SELECT num , COUNT(num) AS cou FROM
    MyNumbers GROUP BY num
    ORDER BY num
)
SELECT MAX(num) AS num
FROM varun
WHERE cou = 1;