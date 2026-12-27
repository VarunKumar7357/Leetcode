# Write your MySQL query statement below
WITH varun AS(
    SELECT employee_id ,
            manager_id 
    FROM Employees         
    where salary<30000 
    AND manager_id IS NOT NULL        
)
SELECT DISTINCT v.employee_id
FROM Employees e RIGHT JOIN
varun v ON  v.manager_id=e.employee_id
WHERE e.employee_id IS NULL
ORDER BY v.employee_id;