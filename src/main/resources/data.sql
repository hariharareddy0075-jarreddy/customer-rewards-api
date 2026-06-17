INSERT INTO customer_transactions VALUES
(1, 201, 'HariHara', 145.00, DATEADD('MONTH', -2, CURRENT_DATE)),
(2, 201, 'HariHara', 95.00, DATEADD('MONTH', -1, CURRENT_DATE)),
(3, 201, 'HariHara', 220.00, CURRENT_DATE),

(4, 202, 'Dileep', 135.00, DATEADD('MONTH', -2, CURRENT_DATE)),
(5, 202, 'Dileep', 85.00, DATEADD('MONTH', -1, CURRENT_DATE)),
(6, 202, 'Dileep', 190.00, CURRENT_DATE),

(7, 203, 'Rohith', 48.00, DATEADD('MONTH', -2, CURRENT_DATE)),
(8, 203, 'Rohith', 72.00, DATEADD('MONTH', -1, CURRENT_DATE)),
(9, 203, 'Rohith', 155.00, CURRENT_DATE),

(10, 204, 'Sai', 49.00, DATEADD('MONTH', -2, CURRENT_DATE)),
(11, 204, 'Sai', 65.00, DATEADD('MONTH', -1, CURRENT_DATE)),
(12, 204, 'Sai', 105.00, CURRENT_DATE),

(13, 205, 'Vamshi', 260.00, DATEADD('MONTH', -2, CURRENT_DATE)),
(14, 205, 'Vamshi', 310.00, DATEADD('MONTH', -1, CURRENT_DATE)),
(15, 205, 'Vamshi', 150.00, CURRENT_DATE),

-- Transaction outside the configured 3-month reward period
(16, 206, 'LegacyCustomer', 500.00, DATEADD('MONTH', -6, CURRENT_DATE));