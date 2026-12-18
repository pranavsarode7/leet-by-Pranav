# Write your MySQL query statement below
SELECT contest_id,
ROUND((COUNT(DISTINCT User_id)/
(SELECT COUNT(*) FROM users) *100),2)AS percentage
FROM Register
GROUP BY contest_id
ORDER BY percentage desc,
Contest_id