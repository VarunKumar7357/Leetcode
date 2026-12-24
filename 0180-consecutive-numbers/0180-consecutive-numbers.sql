# Write your MySQL query statement below
WITH neighbour AS(
    SELECT num,
    LAG(num) OVER(ORDER BY id) AS prev,
    LEAD(num) OVER(ORDER BY id) AS next
    FROM Logs
)
SELECT DISTINCT num AS ConsecutiveNums
FROM neighbour
WHERE num=prev AND num=next;