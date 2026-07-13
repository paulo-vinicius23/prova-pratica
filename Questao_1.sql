SELECT p.*
FROM Pessoa p
LEFT JOIN Fisica f ON f.fisc_pessoa = p.pess_id
WHERE f.fisc_pessoa IS NULL;