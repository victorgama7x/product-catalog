INSERT INTO produtos (name, price)
SELECT 
    CASE 
        WHEN i % 3 = 0 THEN 'Notebook ' || i
        WHEN i % 3 = 1 THEN 'Mouse ' || i
        ELSE 'Teclado ' || i
    END,
    ROUND((RANDOM() * 5000 + 50)::numeric, 2)
FROM generate_series(1, 300) AS s(i);