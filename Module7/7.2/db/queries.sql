USE currency_converter;


SELECT * FROM Currency;


SELECT * FROM Currency
WHERE abbreviation = 'EUR';

SELECT COUNT(*) AS currency_count
FROM Currency;

SELECT * FROM Currency
ORDER BY rate DESC
LIMIT 1;
