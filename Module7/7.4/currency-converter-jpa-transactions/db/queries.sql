USE currency_converter_jpa;

SELECT * FROM Currency;


SELECT * FROM Transaction;


SELECT t.id, t.amount, t.source_currency, t.target_currency
FROM Transaction t
ORDER BY t.id;

SHOW CREATE TABLE Transaction;
