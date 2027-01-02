# Write your MySQL query statement below
WITH varun AS(
    SELECT m.title,
           AVG(r.rating) AS rating
    FROM MovieRating r JOIN 
    Movies m ON m.movie_id= r.movie_id
    WHERE r.created_at BETWEEN '2020-02-01' AND '2020-02-29' 
    GROUP BY r.movie_id , m.title
    ORDER BY rating DESC , m.title ASC
    LIMIT 1        
),
arun AS(
    SELECT u.name,
           COUNT(r.user_id) AS cou
    FROM MovieRating r JOIN 
    Users u ON u.user_id= r.user_id
    GROUP BY r.user_id , u.name
    ORDER BY cou DESC , name ASC
    LIMIT 1       
)

SELECT name AS results FROM arun
UNION ALL
SELECT title AS results FROM varun



