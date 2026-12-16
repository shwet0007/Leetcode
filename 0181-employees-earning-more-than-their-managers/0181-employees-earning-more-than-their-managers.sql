# Write your MySQL query statement below
SELECT e.name as Employee 
FROM Employee as e  INNER JOIN
Employee as f 
ON e.managerId = f.id
Where e.salary > f.salary

