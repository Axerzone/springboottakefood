-- ============================================================
-- 菜品和套餐图片更新 SQL
-- 将 dish 和 setmeal 表中的图片字段更新为本地图片路径
-- 图片文件放在 uploads/ 目录下，下载接口通过 /admin/common/download?name=xxx 访问
-- ============================================================

-- 1. 更新菜品图片（根据菜品名称关键词匹配）
UPDATE dish SET image = 'jiaozi.svg' WHERE name LIKE '%饺子%' OR name LIKE '%水饺%';
UPDATE dish SET image = 'baozi.svg' WHERE name LIKE '%包子%' OR name LIKE '%小笼%';
UPDATE dish SET image = 'miantiao.svg' WHERE name LIKE '%面%' OR name LIKE '%粉%' OR name LIKE '%米线%';
UPDATE dish SET image = 'chaofan.svg' WHERE name LIKE '%炒饭%' OR name LIKE '%盖饭%' OR name LIKE '%炒米%';
UPDATE dish SET image = 'roudan.svg' WHERE name LIKE '%肉蛋堡%' OR name LIKE '%汉堡%' OR name LIKE '%堡%';
UPDATE dish SET image = 'jitui.svg' WHERE name LIKE '%鸡%' AND (name LIKE '%腿%' OR name LIKE '%翅%');
UPDATE dish SET image = 'niupai.svg' WHERE name LIKE '%牛%' AND name LIKE '%排%';
UPDATE dish SET image = 'luzhu.svg' WHERE name LIKE '%卤%' OR name LIKE '%煮%';
UPDATE dish SET image = 'jiaoyan.svg' WHERE name LIKE '%椒盐%' OR name LIKE '%炸%';
UPDATE dish SET image = 'shutiao.svg' WHERE name LIKE '%薯%' OR name LIKE '%土豆%';
UPDATE dish SET image = 'kele.svg' WHERE name LIKE '%饮%' OR name LIKE '%可乐%' OR name LIKE '%雪碧%' OR name LIKE '%饮料%';
UPDATE dish SET image = 'cafe.svg' WHERE name LIKE '%咖啡%' OR name LIKE '%奶茶%' OR name LIKE '%果茶%';
UPDATE dish SET image = 'binggan.svg' WHERE name LIKE '%饼%' OR name LIKE '%糕%';
UPDATE dish SET image = 'salad.svg' WHERE name LIKE '%沙拉%' OR name LIKE '%凉菜%';
UPDATE dish SET image = 'lajiao.svg' WHERE name LIKE '%辣%' OR name LIKE '%麻辣%';
UPDATE dish SET image = 'niupai.svg' WHERE name LIKE '%猪%' AND name LIKE '%排%';
UPDATE dish SET image = 'luzhu.svg' WHERE name LIKE '%烤%';
UPDATE dish SET image = 'salad.svg' WHERE name LIKE '%素%' OR name LIKE '%青菜%';
-- 剩余未匹配的使用默认图
UPDATE dish SET image = 'default.svg' WHERE image IS NULL OR image = '';

-- 2. 更新套餐图片
UPDATE setmeal SET image = 'roudan.svg' WHERE name LIKE '%套餐%' OR name LIKE '%单人%' OR name LIKE '%双人%';
UPDATE setmeal SET image = 'jiaozi.svg' WHERE name LIKE '%饺子%' OR name LIKE '%水饺%';
UPDATE setmeal SET image = 'baozi.svg' WHERE name LIKE '%包子%';
UPDATE setmeal SET image = 'miantiao.svg' WHERE name LIKE '%面%' OR name LIKE '%粉%';
UPDATE setmeal SET image = 'chaofan.svg' WHERE name LIKE '%炒饭%' OR name LIKE '%盖饭%';
UPDATE setmeal SET image = 'niupai.svg' WHERE name LIKE '%牛%';
UPDATE setmeal SET image = 'jitui.svg' WHERE name LIKE '%鸡%';
UPDATE setmeal SET image = 'salad.svg' WHERE name LIKE '%沙拉%';
UPDATE setmeal SET image = 'kele.svg' WHERE name LIKE '%饮%' OR name LIKE '%可乐%';
UPDATE setmeal SET image = 'cafe.svg' WHERE name LIKE '%咖啡%' OR name LIKE '%奶茶%';
-- 剩余未匹配的使用默认图
UPDATE setmeal SET image = 'default.svg' WHERE image IS NULL OR image = '';

-- 3. 验证结果
SELECT '菜品图片更新完成' AS result;
SELECT COUNT(*) AS total_dishes, SUM(CASE WHEN image != '' AND image IS NOT NULL THEN 1 ELSE 0 END) AS with_image FROM dish;
SELECT '套餐图片更新完成' AS result;
SELECT COUNT(*) AS total_setmeals, SUM(CASE WHEN image != '' AND image IS NOT NULL THEN 1 ELSE 0 END) AS with_image FROM setmeal;
