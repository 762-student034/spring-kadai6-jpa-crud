--productsテーブル　レコード登録
INSERT INTO products VALUES(1, 'りんご', 300);
INSERT INTO products VALUES(2, 'みかん', 200);
INSERT INTO products VALUES(3, 'いちご', 500);
INSERT INTO products VALUES(4, 'すいか', 800);
INSERT INTO products VALUES(5, 'もも', 400);
INSERT INTO products VALUES(6, 'キウイ', 550);

--prefsテーブル　レコード登録
INSERT INTO prefs VALUES(1, '北海道');
INSERT INTO prefs VALUES(2, '岩手県');
INSERT INTO prefs VALUES(3, '東京都');
INSERT INTO prefs VALUES(4, '愛知県');
INSERT INTO prefs VALUES(5, '大阪府');
INSERT INTO prefs VALUES(6, '福岡県');
INSERT INTO prefs VALUES(7, '沖縄県');

--membersテーブル　レコード登録
INSERT INTO members(name, pref_id) VALUES('山田', 2);
INSERT INTO members(name, pref_id) VALUES('佐藤', 1);
INSERT INTO members(name, pref_id) VALUES('鈴木', 6);
INSERT INTO members(name, pref_id) VALUES('田中', 4);
INSERT INTO members(name, pref_id) VALUES('山本', 3);
INSERT INTO members(name, pref_id) VALUES('中田', 3);
INSERT INTO members(name, pref_id) VALUES('吉田', 5);
