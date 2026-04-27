INSERT INTO box (tx_ref, weight_limit, battery_capacity, state)
VALUES ('BOX123', 500, 80, 'IDLE');

INSERT INTO item (name, weight, code, box_id)
VALUES ('Item_One', 120, 'ITEM_001', 1);

INSERT INTO item (name, weight, code, box_id)
VALUES ('Item-Two', 80, 'ITEM_002', 1);