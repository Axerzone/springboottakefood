-- MySQL dump 10.13  Distrib 8.3.0, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: sky_take_out
-- ------------------------------------------------------
-- Server version	8.3.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `address_book`
--

DROP TABLE IF EXISTS `address_book`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `address_book` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint NOT NULL COMMENT '用户id',
  `consignee` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '收货人',
  `sex` varchar(2) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '性别',
  `phone` varchar(11) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin NOT NULL COMMENT '手机号',
  `province_code` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '省级区划编号',
  `province_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '省级名称',
  `city_code` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '市级区划编号',
  `city_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '市级名称',
  `district_code` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '区级区划编号',
  `district_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '区级名称',
  `detail` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '详细地址',
  `label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '标签',
  `is_default` tinyint(1) NOT NULL DEFAULT '0' COMMENT '默认 0 否 1是',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin COMMENT='地址簿';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `address_book`
--

LOCK TABLES `address_book` WRITE;
/*!40000 ALTER TABLE `address_book` DISABLE KEYS */;
INSERT INTO `address_book` (`id`, `user_id`, `consignee`, `sex`, `phone`, `province_code`, `province_name`, `city_code`, `city_name`, `district_code`, `district_name`, `detail`, `label`, `is_default`) VALUES (2,4,'东方明珠','0','18273844663','43','湖南省','4301','长沙市','430104','岳麓区','湖南涉外经济学院','3',1);
/*!40000 ALTER TABLE `address_book` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `category`
--

DROP TABLE IF EXISTS `category`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `category` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `type` int DEFAULT NULL COMMENT '类型   1 菜品分类 2 套餐分类',
  `name` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin NOT NULL COMMENT '分类名称',
  `sort` int NOT NULL DEFAULT '0' COMMENT '顺序',
  `status` int DEFAULT NULL COMMENT '分类状态 0:禁用，1:启用',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `create_user` bigint DEFAULT NULL COMMENT '创建人',
  `update_user` bigint DEFAULT NULL COMMENT '修改人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_category_name` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin COMMENT='菜品及套餐分类';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `category`
--

LOCK TABLES `category` WRITE;
/*!40000 ALTER TABLE `category` DISABLE KEYS */;
INSERT INTO `category` (`id`, `type`, `name`, `sort`, `status`, `create_time`, `update_time`, `create_user`, `update_user`) VALUES (11,1,'酒水饮料',10,1,'2022-06-09 22:09:18','2022-06-09 22:09:18',1,1),(12,1,'传统主食',9,1,'2022-06-09 22:09:32','2025-04-17 21:19:56',1,1),(13,2,'人气套餐',12,1,'2022-06-09 22:11:38','2022-06-10 11:04:40',1,1),(15,2,'商务套餐',13,1,'2022-06-09 22:14:10','2022-06-10 11:04:48',1,1),(16,1,'蜀味烤鱼',4,1,'2022-06-09 22:15:37','2025-04-17 21:19:51',1,1),(17,1,'蜀味牛蛙',5,1,'2022-06-09 22:16:14','2025-04-17 21:19:50',1,1),(18,1,'特色蒸菜',6,1,'2022-06-09 22:17:42','2025-04-17 21:19:48',1,1),(19,1,'新鲜时蔬',7,1,'2022-06-09 22:18:12','2025-04-17 21:19:46',1,1),(20,1,'水煮鱼',8,1,'2022-06-09 22:22:29','2022-06-09 22:23:45',1,1),(21,1,'汤类',11,1,'2022-06-10 10:51:47','2022-06-10 10:51:47',1,1),(23,1,'炸串',1,0,'2024-11-15 20:06:17','2024-11-15 21:40:05',1,1),(24,1,'素菜',2,0,'2024-11-15 20:06:35','2024-11-15 20:06:35',1,1);
/*!40000 ALTER TABLE `category` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `dish`
--

DROP TABLE IF EXISTS `dish`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `dish` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin NOT NULL COMMENT '菜品名称',
  `category_id` bigint NOT NULL COMMENT '菜品分类id',
  `price` decimal(10,2) DEFAULT NULL COMMENT '菜品价格',
  `image` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '图片',
  `description` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '描述信息',
  `status` int DEFAULT '1' COMMENT '0 停售 1 起售',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `create_user` bigint DEFAULT NULL COMMENT '创建人',
  `update_user` bigint DEFAULT NULL COMMENT '修改人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_dish_name` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=76 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin COMMENT='菜品';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `dish`
--

LOCK TABLES `dish` WRITE;
/*!40000 ALTER TABLE `dish` DISABLE KEYS */;
INSERT INTO `dish` (`id`, `name`, `category_id`, `price`, `image`, `description`, `status`, `create_time`, `update_time`, `create_user`, `update_user`) VALUES (46,'王老吉',11,6.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/62141be5-48e5-4080-bfd7-3ed6830ad808.png','',1,'2022-06-09 22:40:47','2024-11-27 10:29:27',1,1),(47,'北冰洋',11,4.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/14359265-5a6f-41a0-987b-13f373a326df.png','还是小时候的味道',1,'2022-06-10 09:18:49','2024-11-27 10:29:16',1,1),(48,'雪花啤酒',11,4.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/f9901746-3dd6-42b8-b932-f559296dab29.png','',1,'2022-06-10 09:22:54','2024-11-27 10:29:04',1,1),(49,'米饭',12,2.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/a631922d-f84d-4251-9ee2-2aff7c0b124e.png','精选五常大米',1,'2022-06-10 09:30:17','2024-11-27 10:28:44',1,1),(50,'馒头',12,1.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/1ca4b8c7-467d-49b7-a5ed-64e9ed603c70.png','优质面粉',1,'2022-06-10 09:34:28','2024-11-27 10:28:31',1,1),(51,'老坛酸菜鱼',20,56.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/3a2c3e63-8178-42a9-89b5-fb3061046990.png','原料：汤，草鱼，酸菜',1,'2022-06-10 09:40:51','2024-11-27 10:28:20',1,1),(52,'经典酸菜鮰鱼',20,66.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/f1f1637a-1ba4-4ec2-aa56-7e8c241d7831.png','原料：酸菜，江团，鮰鱼',1,'2022-06-10 09:46:02','2024-11-27 10:28:00',1,1),(53,'蜀味水煮草鱼',20,38.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/6f18791d-44cc-4638-ac2b-d7465d65ff27.png','原料：草鱼，汤',1,'2022-06-10 09:48:37','2024-11-27 10:27:45',1,1),(54,'清炒小油菜',19,18.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/4609474f-bdf9-4ccd-b4ef-1fe553cc0a2c.png','原料：小油菜',1,'2022-06-10 09:51:46','2024-11-27 10:23:37',1,1),(55,'蒜蓉娃娃菜',19,18.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/707f758b-b8db-42dd-886c-1b22e7f78874.png','原料：蒜，娃娃菜',1,'2022-06-10 09:53:37','2024-11-27 10:23:12',1,1),(56,'清炒西兰花',19,18.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/49a33bdb-3aa3-4f40-80d1-cb43bce0a958.png','原料：西兰花',1,'2022-06-10 09:55:44','2024-11-27 10:22:37',1,1),(57,'炝炒圆白菜',19,18.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/66127695-f9ac-4e04-a8a4-e74d8269842d.png','原料：圆白菜',1,'2022-06-10 09:58:35','2024-11-27 10:22:21',1,1),(58,'清蒸鲈鱼',18,98.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/6b76193e-991b-48b7-ac33-153f943a26e5.png','原料：鲈鱼',1,'2022-06-10 10:12:28','2024-11-18 08:27:26',1,1),(59,'东坡肘子',18,1380.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/a2c2fc04-d51f-4094-98a3-16c134ece4e3.png','原料：猪肘棒',1,'2022-06-10 10:24:03','2024-11-17 21:28:13',1,1),(60,'梅菜扣肉',18,58.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/c4f782fd-b2da-47e9-a6c5-c438f2a80079.png','原料：猪肉，梅菜',1,'2022-06-10 10:26:03','2024-11-17 21:20:12',1,1),(61,'剁椒鱼头',18,66.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/a241dc41-5587-43ab-99b5-a2c353c2ae10.png','原料：鲢鱼，剁椒',1,'2022-06-10 10:28:54','2024-11-17 21:18:25',1,1),(62,'金汤酸菜牛蛙',17,88.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/c9c53ba3-0212-4619-b310-c4e15506340c.png','原料：鲜活牛蛙，酸菜',1,'2022-06-10 10:33:05','2024-11-17 21:18:02',1,1),(63,'香锅牛蛙',17,88.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/ca17e08e-ffd9-4602-9265-555e80a67c87.png','配料：鲜活牛蛙，莲藕，青笋',1,'2022-06-10 10:35:40','2024-11-17 21:17:37',1,1),(64,'馋嘴牛蛙',17,88.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/1ebfcefe-e48d-4eeb-872c-3d884d1784c8.png','配料：鲜活牛蛙，丝瓜，黄豆芽',1,'2022-06-10 10:37:52','2024-11-17 21:17:02',1,1),(65,'草鱼2斤',16,68.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/f3e97074-eea7-418d-a74e-adce66a9cc62.png','原料：草鱼，黄豆芽，莲藕',1,'2022-06-10 10:41:08','2024-11-17 21:16:23',1,1),(66,'江团鱼2斤',16,119.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/93162095-6404-4bb2-a743-956b1827a4ab.png','配料：江团鱼，黄豆芽，莲藕',1,'2022-06-10 10:42:42','2024-11-17 21:16:05',1,1),(67,'鮰鱼2斤',16,720.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/e4aa0a53-fd0d-4eda-9a52-42173820d25c.png','原料：鮰鱼，黄豆芽，莲藕',1,'2022-06-10 10:43:56','2024-11-17 21:15:44',1,1),(68,'鸡蛋汤',21,40.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/fc69eada-bc33-4ecd-bcb4-4114f1d7d910.png','配料：鸡蛋，紫菜',1,'2022-06-10 10:54:25','2024-11-17 21:15:09',1,1),(69,'平菇豆腐汤',21,600.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/8a7f11a6-b94b-4550-b5e5-5eef280cbd9f.png','配料：豆腐，平菇',1,'2022-06-10 10:55:02','2024-11-17 21:11:18',1,1),(74,'绿牛',11,2500.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/1e8d12b1-6ac3-44f6-bd99-e0614efeec2f.png','绿牛，味道好极了！哦耶。',0,'2024-11-17 16:10:57','2025-04-16 21:47:49',1,1),(75,'卡毛炒饭',12,500.00,'https://yhmsky.oss-cn-beijing.aliyuncs.com/7fbe1f70-3dd9-4bec-bbc2-68d0ea252827.png','卡毛炒饭，非常好吃!',0,'2024-11-18 08:25:00','2025-04-30 14:12:46',1,1);
/*!40000 ALTER TABLE `dish` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `dish_flavor`
--

DROP TABLE IF EXISTS `dish_flavor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `dish_flavor` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `dish_id` bigint NOT NULL COMMENT '菜品',
  `name` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '口味名称',
  `value` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '口味数据list',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=128 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin COMMENT='菜品口味关系表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `dish_flavor`
--

LOCK TABLES `dish_flavor` WRITE;
/*!40000 ALTER TABLE `dish_flavor` DISABLE KEYS */;
INSERT INTO `dish_flavor` (`id`, `dish_id`, `name`, `value`) VALUES (40,10,'甜味','[\"无糖\",\"少糖\",\"半糖\",\"多糖\",\"全糖\"]'),(41,7,'忌口','[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]'),(42,7,'温度','[\"热饮\",\"常温\",\"去冰\",\"少冰\",\"多冰\"]'),(45,6,'忌口','[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]'),(46,6,'辣度','[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]'),(47,5,'辣度','[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]'),(48,5,'甜味','[\"无糖\",\"少糖\",\"半糖\",\"多糖\",\"全糖\"]'),(49,2,'甜味','[\"无糖\",\"少糖\",\"半糖\",\"多糖\",\"全糖\"]'),(50,4,'甜味','[\"无糖\",\"少糖\",\"半糖\",\"多糖\",\"全糖\"]'),(51,3,'甜味','[\"无糖\",\"少糖\",\"半糖\",\"多糖\",\"全糖\"]'),(52,3,'忌口','[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]'),(104,74,'甜味','[\"少糖\",\"半糖\",\"多糖\"]'),(106,69,'辣度','[\"不辣\",\"微辣\",\"中辣\"]'),(107,68,'辣度','[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]'),(108,67,'辣度','[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]'),(109,66,'辣度','[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]'),(110,65,'辣度','[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]'),(111,64,'辣度','[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]'),(112,63,'辣度','[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]'),(113,62,'辣度','[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]'),(114,61,'甜味','[\"半糖\",\"多糖\",\"全糖\"]'),(115,60,'忌口','[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]'),(118,57,'忌口','[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]'),(119,56,'忌口','[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]'),(120,54,'忌口','[\"不要葱\",\"不要蒜\",\"不要香菜\"]'),(121,53,'忌口','[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]'),(122,53,'辣度','[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]'),(123,52,'忌口','[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]'),(124,52,'辣度','[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]'),(125,51,'忌口','[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]'),(126,51,'辣度','[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]'),(127,75,'辣度','[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]');
/*!40000 ALTER TABLE `dish_flavor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `employee`
--

DROP TABLE IF EXISTS `employee`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employee` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin NOT NULL COMMENT '姓名',
  `username` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin NOT NULL COMMENT '用户名',
  `password` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin NOT NULL COMMENT '密码',
  `phone` varchar(11) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin NOT NULL COMMENT '手机号',
  `sex` varchar(2) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin NOT NULL COMMENT '性别',
  `id_number` varchar(18) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin NOT NULL COMMENT '身份证号',
  `status` int NOT NULL DEFAULT '1' COMMENT '状态 0:禁用，1:启用',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `create_user` bigint DEFAULT NULL COMMENT '创建人',
  `update_user` bigint DEFAULT NULL COMMENT '修改人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin COMMENT='员工信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employee`
--

LOCK TABLES `employee` WRITE;
/*!40000 ALTER TABLE `employee` DISABLE KEYS */;
INSERT INTO `employee` (`id`, `name`, `username`, `password`, `phone`, `sex`, `id_number`, `status`, `create_time`, `update_time`, `create_user`, `update_user`) VALUES (1,'管理员','admin','e10adc3949ba59abbe56e057f20f883e','13812312312','1','110101199001010047',1,'2022-02-15 15:51:20','2022-02-17 09:16:20',1,1),(2,'卡毛','公孙卡','e10adc3949ba59abbe56e057f20f883e','13812138388','女','431222200807162',1,'2024-11-13 21:24:01','2024-11-15 19:32:36',1,1),(3,'蛤蟆','欧阳盘','e10adc3949ba59abbe56e057f20f883e','18873804443','女','431222098751111111',1,'2024-11-13 21:29:32','2024-11-15 19:39:01',1,1),(4,'盘小蛙','欧阳蛙','e10adc3949ba59abbe56e057f20f883e','18312138999','女','441222123807162',1,'2024-11-14 11:54:52','2024-11-14 11:54:52',1,1),(6,'卡小蛙','公孙蛙','e10adc3949ba59abbe56e057f20f883e','18318758999','女','451452123807162',1,'2024-11-14 11:58:46','2024-11-14 11:58:46',1,1);
/*!40000 ALTER TABLE `employee` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `order_detail`
--

DROP TABLE IF EXISTS `order_detail`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `order_detail` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '名字',
  `image` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '图片',
  `order_id` bigint NOT NULL COMMENT '订单id',
  `dish_id` bigint DEFAULT NULL COMMENT '菜品id',
  `setmeal_id` bigint DEFAULT NULL COMMENT '套餐id',
  `dish_flavor` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '口味',
  `number` int NOT NULL DEFAULT '1' COMMENT '数量',
  `amount` decimal(10,2) NOT NULL COMMENT '金额',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin COMMENT='订单明细表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `order_detail`
--

LOCK TABLES `order_detail` WRITE;
/*!40000 ALTER TABLE `order_detail` DISABLE KEYS */;
INSERT INTO `order_detail` (`id`, `name`, `image`, `order_id`, `dish_id`, `setmeal_id`, `dish_flavor`, `number`, `amount`) VALUES (5,'馋嘴牛蛙','https://yhmsky.oss-cn-beijing.aliyuncs.com/1ebfcefe-e48d-4eeb-872c-3d884d1784c8.png',4,64,NULL,'中辣',1,88.00),(6,'香锅牛蛙','https://yhmsky.oss-cn-beijing.aliyuncs.com/ca17e08e-ffd9-4602-9265-555e80a67c87.png',4,63,NULL,'不辣',2,88.00),(7,'江团鱼2斤','https://yhmsky.oss-cn-beijing.aliyuncs.com/93162095-6404-4bb2-a743-956b1827a4ab.png',5,66,NULL,'不辣',1,119.00),(8,'草鱼2斤','https://yhmsky.oss-cn-beijing.aliyuncs.com/f3e97074-eea7-418d-a74e-adce66a9cc62.png',5,65,NULL,'不辣',1,68.00),(9,'鮰鱼2斤','https://yhmsky.oss-cn-beijing.aliyuncs.com/e4aa0a53-fd0d-4eda-9a52-42173820d25c.png',6,67,NULL,'不辣',1,720.00),(10,'馋嘴牛蛙','https://yhmsky.oss-cn-beijing.aliyuncs.com/1ebfcefe-e48d-4eeb-872c-3d884d1784c8.png',6,64,NULL,'不辣',1,88.00),(11,'剁椒鱼头','https://yhmsky.oss-cn-beijing.aliyuncs.com/a241dc41-5587-43ab-99b5-a2c353c2ae10.png',7,61,NULL,'半糖',1,66.00),(12,'东坡肘子','https://yhmsky.oss-cn-beijing.aliyuncs.com/a2c2fc04-d51f-4094-98a3-16c134ece4e3.png',7,59,NULL,NULL,1,1380.00),(13,'清蒸鲈鱼','https://yhmsky.oss-cn-beijing.aliyuncs.com/6b76193e-991b-48b7-ac33-153f943a26e5.png',8,58,NULL,NULL,1,98.00),(14,'卡毛炒饭','https://yhmsky.oss-cn-beijing.aliyuncs.com/331fd1a2-d5e9-4a49-a52e-65e7f90c3841.png',8,75,NULL,'微辣',1,500.00),(15,'卡毛炒饭','https://yhmsky.oss-cn-beijing.aliyuncs.com/331fd1a2-d5e9-4a49-a52e-65e7f90c3841.png',9,75,NULL,'不辣',1,500.00),(16,'卡毛炒饭','https://yhmsky.oss-cn-beijing.aliyuncs.com/331fd1a2-d5e9-4a49-a52e-65e7f90c3841.png',10,75,NULL,'中辣',1,500.00),(17,'炝炒圆白菜','https://sky-itcast.oss-cn-beijing.aliyuncs.com/22f59feb-0d44-430e-a6cd-6a49f27453ca.png',11,57,NULL,'不要葱',1,18.00),(18,'平菇豆腐汤','https://yhmsky.oss-cn-beijing.aliyuncs.com/8a7f11a6-b94b-4550-b5e5-5eef280cbd9f.png',11,69,NULL,'中辣',1,600.00),(19,'炝炒圆白菜','https://yhmsky.oss-cn-beijing.aliyuncs.com/66127695-f9ac-4e04-a8a4-e74d8269842d.png',12,57,NULL,'不要葱',2,18.00),(20,'清炒西兰花','https://yhmsky.oss-cn-beijing.aliyuncs.com/49a33bdb-3aa3-4f40-80d1-cb43bce0a958.png',12,56,NULL,'不要葱',1,18.00),(21,'蒜蓉娃娃菜','https://yhmsky.oss-cn-beijing.aliyuncs.com/707f758b-b8db-42dd-886c-1b22e7f78874.png',12,55,NULL,NULL,1,18.00),(22,'北冰洋','https://yhmsky.oss-cn-beijing.aliyuncs.com/14359265-5a6f-41a0-987b-13f373a326df.png',12,47,NULL,NULL,1,4.00),(23,'东坡肘子','https://yhmsky.oss-cn-beijing.aliyuncs.com/a2c2fc04-d51f-4094-98a3-16c134ece4e3.png',12,59,NULL,NULL,1,1380.00);
/*!40000 ALTER TABLE `order_detail` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `number` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '订单号',
  `status` int NOT NULL DEFAULT '1' COMMENT '订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消 7退款',
  `user_id` bigint NOT NULL COMMENT '下单用户',
  `address_book_id` bigint NOT NULL COMMENT '地址id',
  `order_time` datetime NOT NULL COMMENT '下单时间',
  `checkout_time` datetime DEFAULT NULL COMMENT '结账时间',
  `pay_method` int NOT NULL DEFAULT '1' COMMENT '支付方式 1微信,2支付宝',
  `pay_status` tinyint NOT NULL DEFAULT '0' COMMENT '支付状态 0未支付 1已支付 2退款',
  `amount` decimal(10,2) NOT NULL COMMENT '实收金额',
  `remark` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '备注',
  `phone` varchar(11) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '手机号',
  `address` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '地址',
  `user_name` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '用户名称',
  `consignee` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '收货人',
  `cancel_reason` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '订单取消原因',
  `rejection_reason` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '订单拒绝原因',
  `cancel_time` datetime DEFAULT NULL COMMENT '订单取消时间',
  `estimated_delivery_time` datetime DEFAULT NULL COMMENT '预计送达时间',
  `delivery_status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '配送状态  1立即送出  0选择具体时间',
  `delivery_time` datetime DEFAULT NULL COMMENT '送达时间',
  `pack_amount` int DEFAULT NULL COMMENT '打包费',
  `tableware_number` int DEFAULT NULL COMMENT '餐具数量',
  `tableware_status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '餐具数量状态  1按餐量提供  0选择具体数量',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin COMMENT='订单表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
INSERT INTO `orders` (`id`, `number`, `status`, `user_id`, `address_book_id`, `order_time`, `checkout_time`, `pay_method`, `pay_status`, `amount`, `remark`, `phone`, `address`, `user_name`, `consignee`, `cancel_reason`, `rejection_reason`, `cancel_time`, `estimated_delivery_time`, `delivery_status`, `delivery_time`, `pack_amount`, `tableware_number`, `tableware_status`) VALUES (4,'1732438795963',6,4,2,'2024-11-24 16:59:56',NULL,1,0,273.00,'','18273844663',NULL,NULL,'东方明珠','该订单以超时，自动取消该订单',NULL,'2024-11-25 10:12:00','2024-11-24 17:59:00',0,NULL,3,0,0),(5,'1732450949246',6,4,2,'2024-11-24 20:22:29',NULL,1,0,195.00,'','18273844663',NULL,NULL,'东方明珠','该订单以超时，自动取消该订单',NULL,'2024-11-25 10:12:00','2024-11-24 21:22:00',0,NULL,2,0,0),(6,'1732500803794',6,4,2,'2024-11-25 10:13:24',NULL,1,0,816.00,'','18273844663',NULL,NULL,'东方明珠','该订单以超时，自动取消该订单',NULL,'2024-11-25 10:14:00','2024-11-25 11:13:00',0,NULL,2,0,0),(7,'1732501398635',5,4,2,'2024-11-25 10:23:19','2024-11-25 10:23:27',1,1,1454.00,'','18273844663',NULL,NULL,'东方明珠',NULL,NULL,NULL,'2024-11-25 11:23:00',0,'2024-11-25 21:22:11',2,0,0),(8,'1732540993153',5,4,2,'2024-11-25 21:23:13','2024-11-25 21:23:14',1,1,606.00,'','18273844663',NULL,NULL,'东方明珠',NULL,NULL,NULL,'2024-11-25 22:23:00',0,'2024-11-25 21:46:49',2,0,0),(9,'1732542360571',6,4,2,'2024-11-25 21:46:01','2024-11-25 21:46:04',1,2,507.00,'','18273844663',NULL,NULL,'东方明珠',NULL,'订单量较多，暂时无法接单','2024-11-25 21:46:38','2024-11-25 22:45:00',0,NULL,1,0,0),(10,'1732542821699',5,4,2,'2024-11-25 21:53:42','2024-11-25 21:54:09',1,1,507.00,'','18273844663',NULL,NULL,'东方明珠','该订单以超时，自动取消该订单',NULL,'2024-11-25 21:54:00','2024-11-25 22:53:00',0,'2025-01-25 11:47:51',1,0,0),(11,'1732619573000',5,4,2,'2024-11-26 19:12:53','2024-11-26 19:12:55',1,1,626.00,'','18273844663',NULL,NULL,'东方明珠',NULL,NULL,NULL,'2024-11-26 20:12:00',0,'2024-11-26 19:14:38',2,0,0),(12,'1744003086966',6,4,2,'2025-04-07 13:18:07',NULL,1,0,1468.00,'','18273844663',NULL,NULL,'东方明珠','该订单以超时，自动取消该订单',NULL,'2025-04-12 19:31:00','2025-04-07 14:18:00',0,NULL,6,0,0);
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `setmeal`
--

DROP TABLE IF EXISTS `setmeal`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `setmeal` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `category_id` bigint NOT NULL COMMENT '菜品分类id',
  `name` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin NOT NULL COMMENT '套餐名称',
  `price` decimal(10,2) NOT NULL COMMENT '套餐价格',
  `status` int DEFAULT '1' COMMENT '售卖状态 0:停售 1:起售',
  `description` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '描述信息',
  `image` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '图片',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `create_user` bigint DEFAULT NULL COMMENT '创建人',
  `update_user` bigint DEFAULT NULL COMMENT '修改人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_setmeal_name` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=34 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin COMMENT='套餐';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `setmeal`
--

LOCK TABLES `setmeal` WRITE;
/*!40000 ALTER TABLE `setmeal` DISABLE KEYS */;
INSERT INTO `setmeal` (`id`, `category_id`, `name`, `price`, `status`, `description`, `image`, `create_time`, `update_time`, `create_user`, `update_user`) VALUES (33,15,'卡毛蛤蟆一碗香',3000.00,0,'味道赛农药，非常好吃哦！','https://yhmsky.oss-cn-beijing.aliyuncs.com/27f776c9-0e99-482e-86ef-b8756598d6c9.png','2024-11-22 16:14:30','2025-04-17 21:15:52',1,1);
/*!40000 ALTER TABLE `setmeal` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `setmeal_dish`
--

DROP TABLE IF EXISTS `setmeal_dish`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `setmeal_dish` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `setmeal_id` bigint DEFAULT NULL COMMENT '套餐id',
  `dish_id` bigint DEFAULT NULL COMMENT '菜品id',
  `name` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '菜品名称 （冗余字段）',
  `price` decimal(10,2) DEFAULT NULL COMMENT '菜品单价（冗余字段）',
  `copies` int DEFAULT NULL COMMENT '菜品份数',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=59 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin COMMENT='套餐菜品关系';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `setmeal_dish`
--

LOCK TABLES `setmeal_dish` WRITE;
/*!40000 ALTER TABLE `setmeal_dish` DISABLE KEYS */;
INSERT INTO `setmeal_dish` (`id`, `setmeal_id`, `dish_id`, `name`, `price`, `copies`) VALUES (53,33,66,'江团鱼2斤',119.00,1),(54,33,64,'馋嘴牛蛙',88.00,1),(55,33,63,'香锅牛蛙',88.00,1),(56,33,62,'金汤酸菜牛蛙',88.00,1),(57,33,75,'卡毛炒饭',500.00,1),(58,33,46,'王老吉',6.00,1);
/*!40000 ALTER TABLE `setmeal_dish` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shopping_cart`
--

DROP TABLE IF EXISTS `shopping_cart`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `shopping_cart` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '商品名称',
  `image` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '图片',
  `user_id` bigint NOT NULL COMMENT '主键',
  `dish_id` bigint DEFAULT NULL COMMENT '菜品id',
  `setmeal_id` bigint DEFAULT NULL COMMENT '套餐id',
  `dish_flavor` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '口味',
  `number` int NOT NULL DEFAULT '1' COMMENT '数量',
  `amount` decimal(10,2) NOT NULL COMMENT '金额',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin COMMENT='购物车';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shopping_cart`
--

LOCK TABLES `shopping_cart` WRITE;
/*!40000 ALTER TABLE `shopping_cart` DISABLE KEYS */;
/*!40000 ALTER TABLE `shopping_cart` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `openid` varchar(45) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '微信用户唯一标识',
  `name` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '姓名',
  `phone` varchar(11) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '手机号',
  `sex` varchar(2) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '性别',
  `id_number` varchar(18) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '身份证号',
  `avatar` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin DEFAULT NULL COMMENT '头像',
  `create_time` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin COMMENT='用户信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` (`id`, `openid`, `name`, `phone`, `sex`, `id_number`, `avatar`, `create_time`) VALUES (4,'o0PLt6y7GC1ctVhgo6wY0mjCUV7A',NULL,NULL,NULL,NULL,NULL,'2024-11-21 20:27:10');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- ============================================================
-- 新增表：用户评价表
-- ============================================================
DROP TABLE IF EXISTS `review`;
CREATE TABLE `review` (
  `id`            BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
  `user_id`       BIGINT       NOT NULL COMMENT '评价用户ID',
  `order_id`      BIGINT       NOT NULL COMMENT '关联订单ID',
  `dish_id`       BIGINT       DEFAULT NULL COMMENT '评价菜品ID（单品评价时填）',
  `score`         TINYINT      NOT NULL DEFAULT 5 COMMENT '评分1-5星',
  `content`       VARCHAR(500) DEFAULT NULL COMMENT '评价文字内容',
  `images`        VARCHAR(1000) DEFAULT NULL COMMENT '评价图片URL，多个逗号分隔',
  `reply_content` VARCHAR(500) DEFAULT NULL COMMENT '商家回复内容',
  `reply_time`    DATETIME     DEFAULT NULL COMMENT '商家回复时间',
  `status`        TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1显示 0隐藏',
  `create_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_user`   BIGINT       DEFAULT NULL,
  `update_user`   BIGINT       DEFAULT NULL,
  INDEX `idx_user_id`  (`user_id`),
  INDEX `idx_order_id` (`order_id`),
  INDEX `idx_dish_id`  (`dish_id`),
  INDEX `idx_status`   (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户评价表';

-- ============================================================
-- 新增表：优惠券/折扣表
-- ============================================================
DROP TABLE IF EXISTS `coupon`;
CREATE TABLE `coupon` (
  `id`                BIGINT         NOT NULL AUTO_INCREMENT PRIMARY KEY,
  `name`              VARCHAR(64)    NOT NULL COMMENT '优惠券名称',
  `type`              TINYINT        NOT NULL COMMENT '类型：1满减 2折扣 3立减',
  `threshold_amount`  DECIMAL(10,2)  DEFAULT NULL COMMENT '满减门槛（满X元）',
  `discount_value`    DECIMAL(10,2)  NOT NULL COMMENT '优惠值（减Y元或打Z折）',
  `max_discount`      DECIMAL(10,2)  DEFAULT NULL COMMENT '最大折扣金额',
  `valid_from`        DATETIME       NOT NULL COMMENT '有效期开始',
  `valid_until`       DATETIME       NOT NULL COMMENT '有效期结束',
  `total_quantity`    INT            NOT NULL DEFAULT 0 COMMENT '发放总量',
  `used_quantity`     INT            NOT NULL DEFAULT 0 COMMENT '已使用数量',
  `per_user_limit`    INT            NOT NULL DEFAULT 1 COMMENT '每人限领张数',
  `scope_type`        TINYINT        NOT NULL DEFAULT 1 COMMENT '适用范围：1全场 2指定商品/套餐',
  `status`            TINYINT        NOT NULL DEFAULT 1 COMMENT '状态：1启用 0禁用',
  `create_time`       DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time`       DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_user`       BIGINT         DEFAULT NULL,
  `update_user`       BIGINT         DEFAULT NULL,
  INDEX `idx_type`   (`type`),
  INDEX `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='优惠券/折扣表';

-- ============================================================
-- 新增表：优惠券关联商品表
-- ============================================================
DROP TABLE IF EXISTS `coupon_dish`;
CREATE TABLE `coupon_dish` (
  `id`         BIGINT  NOT NULL AUTO_INCREMENT PRIMARY KEY,
  `coupon_id`  BIGINT  NOT NULL COMMENT '优惠券ID',
  `dish_id`    BIGINT  DEFAULT NULL COMMENT '关联菜品ID',
  `setmeal_id` BIGINT  DEFAULT NULL COMMENT '关联套餐ID',
  INDEX `idx_coupon_id` (`coupon_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='优惠券关联商品/套餐表';

-- ============================================================
-- 新增表：店铺营业设置表
-- ============================================================
DROP TABLE IF EXISTS `store_settings`;
CREATE TABLE `store_settings` (
  `id`                        BIGINT        NOT NULL AUTO_INCREMENT PRIMARY KEY,
  `monday_open`               TIME          DEFAULT '09:00:00' COMMENT '周一开门时间',
  `monday_close`              TIME          DEFAULT '22:00:00' COMMENT '周一关门时间',
  `tuesday_open`              TIME          DEFAULT '09:00:00',
  `tuesday_close`             TIME          DEFAULT '22:00:00',
  `wednesday_open`            TIME          DEFAULT '09:00:00',
  `wednesday_close`           TIME          DEFAULT '22:00:00',
  `thursday_open`             TIME          DEFAULT '09:00:00',
  `thursday_close`            TIME          DEFAULT '22:00:00',
  `friday_open`               TIME          DEFAULT '09:00:00',
  `friday_close`              TIME          DEFAULT '22:00:00',
  `saturday_open`             TIME          DEFAULT '09:00:00',
  `saturday_close`            TIME          DEFAULT '22:00:00',
  `sunday_open`               TIME          DEFAULT '09:00:00',
  `sunday_close`              TIME          DEFAULT '22:00:00',
  `announcement`              VARCHAR(500)  DEFAULT NULL COMMENT '店铺公告',
  `is_business_hours_enabled` TINYINT      DEFAULT 1 COMMENT '是否启用营业时间限制',
  `update_time`              DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `update_user`              BIGINT        DEFAULT NULL,
  UNIQUE KEY `uk_id` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='店铺营业设置表';
INSERT IGNORE INTO `store_settings` (`id`) VALUES (1);

-- ============================================================
-- 新增表：运营通知表
-- ============================================================
DROP TABLE IF EXISTS `notice`;
CREATE TABLE `notice` (
  `id`           BIGINT        NOT NULL AUTO_INCREMENT PRIMARY KEY,
  `type`         TINYINT       NOT NULL COMMENT '类型：1系统通知 2促销通知 3节日通知',
  `title`        VARCHAR(100)  NOT NULL COMMENT '通知标题',
  `content`      TEXT          NOT NULL COMMENT '通知内容',
  `status`       TINYINT       NOT NULL DEFAULT 1 COMMENT '状态：1上线 0下线',
  `priority`     INT           NOT NULL DEFAULT 0 COMMENT '优先级，数字越大越靠前',
  `publish_time` DATETIME      DEFAULT NULL COMMENT '发布时间',
  `create_time`  DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time`  DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_user`  BIGINT        DEFAULT NULL,
  `update_user`  BIGINT        DEFAULT NULL,
  INDEX `idx_type`   (`type`),
  INDEX `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='运营通知表';

-- Dump completed on 2025-12-07 21:26:08
