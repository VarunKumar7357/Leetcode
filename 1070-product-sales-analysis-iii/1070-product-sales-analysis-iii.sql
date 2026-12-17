# Write your MySQL query statement below
WITH sale AS(
    SELECT product_id,
           year As first_year,
           quantity,
           price,
           RANK() OVER (PARTITION BY product_id ORDER BY year ASC) AS rnk
    FROM Sales       
)
SELECT product_id,
       first_year,
       quantity,
       price
    FROM sale
    where rnk=1;   