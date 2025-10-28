<<<<<<< HEAD
/*
Navicat MySQL Data Transfer

Source Server         : cx
Source Server Version : 80015
Source Host           : localhost:3306
Source Database       : studyroomdb

Target Server Type    : MYSQL
Target Server Version : 80015
File Encoding         : 65001

Date: 2024-12-20 03:49:26
*/

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for cards
-- ----------------------------
DROP TABLE IF EXISTS `cards`;
CREATE TABLE `cards` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `card_type_id` int(11) DEFAULT NULL,
  `card_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `tip1` varchar(255) DEFAULT NULL,
  `tip2` varchar(255) DEFAULT NULL,
  `tip2_time` varchar(255) DEFAULT NULL,
  `tip3` varchar(255) DEFAULT NULL,
  `vip_price` varchar(255) DEFAULT NULL,
  `price` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `card_type_id` (`card_type_id`),
  CONSTRAINT `cards_ibfk_1` FOREIGN KEY (`card_type_id`) REFERENCES `card_types` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of cards
-- ----------------------------
INSERT INTO `cards` VALUES ('1', '1', '2小时', '有效期1天', '仅【天河店】自习室可用', '2小时', '购买后需在60天内激活', '10', '20');
INSERT INTO `cards` VALUES ('2', '1', '4小时', '有效期1天', '仅【白云店】自习室可用', '4小时', '购买后需在60天内激活', '10', '20');
INSERT INTO `cards` VALUES ('3', '2', '一次', '有效期1天', '仅【花都店】自习室可用', '4小时', '购买后需在60天内激活', '10', '20');
INSERT INTO `cards` VALUES ('4', '1', '6小时\r\n', '有效期1天', '仅【荔湾店】自习室可用', '6小时', '购买后需在60天内激活', '10', '20');
INSERT INTO `cards` VALUES ('5', '2', '两次', '有效期1天', '仅【番禺店】自习室可用', '两次', '购买后需在60天内激活', '10', '20');
INSERT INTO `cards` VALUES ('6', '2', '三次', '有效期1天', '仅【从化店】自习室可用', '三次', '购买后需在60天内激活', '10', '20');
INSERT INTO `cards` VALUES ('7', '1', '12小时', '有效期1天', '仅【黄埔店】自习室可用', '6小时', '购买后需在60天内激活', '10', '20');

-- ----------------------------
-- Table structure for card_types
-- ----------------------------
DROP TABLE IF EXISTS `card_types`;
CREATE TABLE `card_types` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `title` varchar(255) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of card_types
-- ----------------------------
INSERT INTO `card_types` VALUES ('1', '时长卡');
INSERT INTO `card_types` VALUES ('2', '次卡');

-- ----------------------------
-- Table structure for notification
-- ----------------------------
DROP TABLE IF EXISTS `notification`;
CREATE TABLE `notification` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL,
  `title` varchar(100) NOT NULL,
  `content` text,
  `status` tinyint(4) DEFAULT '0' COMMENT '0: 未读, 1: 已读',
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of notification
-- ----------------------------
INSERT INTO `notification` VALUES ('1', '1', '对我的', '恶妇', '0', '2024-12-18 14:52:04');

-- ----------------------------
-- Table structure for reservations
-- ----------------------------
DROP TABLE IF EXISTS `reservations`;
CREATE TABLE `reservations` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `seat_id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `reservation_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `user_id` (`user_id`),
  KEY `reservations_ibfk_1` (`seat_id`),
  CONSTRAINT `reservations_ibfk_1` FOREIGN KEY (`seat_id`) REFERENCES `seats` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `reservations_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of reservations
-- ----------------------------

-- ----------------------------
-- Table structure for seats
-- ----------------------------
DROP TABLE IF EXISTS `seats`;
CREATE TABLE `seats` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `store_id` int(11) NOT NULL,
  `seat_name` varchar(10) NOT NULL,
  `occupied` tinyint(1) NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY `store_id` (`store_id`),
  CONSTRAINT `seats_ibfk_1` FOREIGN KEY (`store_id`) REFERENCES `stores` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of seats
-- ----------------------------
INSERT INTO `seats` VALUES ('1', '1', 'A1', '0');
INSERT INTO `seats` VALUES ('2', '1', 'A2', '0');
INSERT INTO `seats` VALUES ('3', '1', 'A3', '1');
INSERT INTO `seats` VALUES ('4', '2', 'B1', '0');
INSERT INTO `seats` VALUES ('5', '3', 'C1', '0');
INSERT INTO `seats` VALUES ('6', '4', 'D1', '0');
INSERT INTO `seats` VALUES ('7', '5', 'E1', '0');
INSERT INTO `seats` VALUES ('8', '6', 'F1', '0');

-- ----------------------------
-- Table structure for stores
-- ----------------------------
DROP TABLE IF EXISTS `stores`;
CREATE TABLE `stores` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `address` varchar(255) NOT NULL,
  `start_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `store_img` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of stores
-- ----------------------------
INSERT INTO `stores` VALUES ('1', '天河自习室', '天河区', '9:00-18:00', 'http://localhost:8081/api/images/1.jpg');
INSERT INTO `stores` VALUES ('2', '白云自习室', '白云区', '9:00-18:00', 'http://localhost:8081/api/images/2.jpg');
INSERT INTO `stores` VALUES ('3', '花都自习室', '花都区', '9:00-18:00', 'http://localhost:8081/api/images/3.jpg');
INSERT INTO `stores` VALUES ('4', '荔湾自习室', '荔湾区', '9:00-18:00', 'http://localhost:8081/api/images/4.jpg');
INSERT INTO `stores` VALUES ('5', '番禺自习室', '番禺区', '9:00-18:00', 'http://localhost:8081/api/images/5.jpg');
INSERT INTO `stores` VALUES ('6', '从化自习室', '从化区', '9:00-18:00', 'http://localhost:8081/api/images/6.jpg');

-- ----------------------------
-- Table structure for store_detail
-- ----------------------------
DROP TABLE IF EXISTS `store_detail`;
CREATE TABLE `store_detail` (
  `id` int(11) NOT NULL,
  `store_id` int(11) DEFAULT NULL,
  `open_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  ` close_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `store_id` (`store_id`),
  CONSTRAINT `store_detail_ibfk_1` FOREIGN KEY (`store_id`) REFERENCES `stores` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of store_detail
-- ----------------------------
INSERT INTO `store_detail` VALUES ('1', '1', '9:00', '18:00', '环境优雅，设施齐全，适合专心学习。');
INSERT INTO `store_detail` VALUES ('2', '2', '9:00', '18:00', '环境优雅，设施齐全，适合专心学习。');
INSERT INTO `store_detail` VALUES ('3', '3', '9:00', '18:00', '环境优雅，设施齐全，适合专心学习。');
INSERT INTO `store_detail` VALUES ('4', '4', '9:00', '18:00', '环境优雅，设施齐全，适合专心学习。');
INSERT INTO `store_detail` VALUES ('5', '5', '9:00', '18:00', '环境优雅，设施齐全，适合专心学习。');
INSERT INTO `store_detail` VALUES ('6', '6', '9:00', '18:00', '环境优雅，设施齐全，适合专心学习。');

-- ----------------------------
-- Table structure for study_card_order
-- ----------------------------
DROP TABLE IF EXISTS `study_card_order`;
CREATE TABLE `study_card_order` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_name` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `card_name` varchar(255) NOT NULL,
  `duration` varchar(11) NOT NULL COMMENT 'Duration in hours',
  `price` decimal(10,2) NOT NULL,
  `purchase_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `status` varchar(50) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of study_card_order
-- ----------------------------
INSERT INTO `study_card_order` VALUES ('12', 'cx1', '时长卡', '2小时', '10.00', '2024-12-20 03:47:52', '未使用');

-- ----------------------------
-- Table structure for study_record
-- ----------------------------
DROP TABLE IF EXISTS `study_record`;
CREATE TABLE `study_record` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL,
  `start_time` timestamp NOT NULL,
  `end_time` timestamp NULL DEFAULT NULL,
  `duration` int(11) DEFAULT NULL COMMENT '学习时长（分钟）',
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of study_record
-- ----------------------------

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL,
  `nickname` varchar(50) DEFAULT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `email` varchar(50) DEFAULT NULL,
  `birthdate` date DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES ('1', 'chenxuan', '4297f44b13955235245b2497399d7a93', '陈轩', '13380056804', '3161968887@qq.com', null, null);
INSERT INTO `user` VALUES ('2', 'zt', '4297f44b13955235245b2497399d7a93', '邹彤', '12312123', '123123123', null, null);
INSERT INTO `user` VALUES ('5', 'cx', '4297f44b13955235245b2497399d7a93', '陈轩', '13380056804', '3161968887@qq.com', '2024-12-20', '北京市-北京市-东城区');
INSERT INTO `user` VALUES ('6', 'cx1', '4297f44b13955235245b2497399d7a93', '陈轩', '13380056804', '3161968887@qq.com', '2024-12-20', '北京市-北京市-东城区');

-- ----------------------------
-- View structure for v_cards
-- ----------------------------
DROP VIEW IF EXISTS `v_cards`;
CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_cards` AS select `cards`.`id` AS `id`,`cards`.`card_type_id` AS `card_type_id`,`cards`.`card_time` AS `card_time`,`cards`.`tip1` AS `tip1`,`cards`.`tip2` AS `tip2`,`cards`.`tip2_time` AS `tip2_time`,`cards`.`tip3` AS `tip3`,`cards`.`vip_price` AS `vip_price`,`cards`.`price` AS `price`,`card_types`.`title` AS `title` from (`cards` join `card_types` on((`cards`.`card_type_id` = `card_types`.`id`))) ;

-- ----------------------------
-- View structure for v_seats
-- ----------------------------
DROP VIEW IF EXISTS `v_seats`;
CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_seats` AS select `stores`.`name` AS `name`,`seats`.`seat_name` AS `seat_name`,`seats`.`occupied` AS `occupied`,`seats`.`store_id` AS `store_id`,`seats`.`id` AS `id` from (`stores` join `seats` on((`seats`.`store_id` = `stores`.`id`))) ;

-- ----------------------------
-- View structure for v_store
-- ----------------------------
DROP VIEW IF EXISTS `v_store`;
CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_store` AS select `stores`.`name` AS `name`,`stores`.`address` AS `address`,`stores`.`store_img` AS `store_img`,`store_detail`.`store_id` AS `store_id`,`store_detail`.`open_time` AS `open_time`,`store_detail`.` close_time` AS `close_time`,`store_detail`.`description` AS `description` from (`stores` join `store_detail` on((`store_detail`.`store_id` = `stores`.`id`))) ;
=======
/*
Navicat MySQL Data Transfer

Source Server         : cx
Source Server Version : 80015
Source Host           : localhost:3306
Source Database       : studyroomdb

Target Server Type    : MYSQL
Target Server Version : 80015
File Encoding         : 65001

Date: 2024-12-20 03:49:26
*/

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for cards
-- ----------------------------
DROP TABLE IF EXISTS `cards`;
CREATE TABLE `cards` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `card_type_id` int(11) DEFAULT NULL,
  `card_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `tip1` varchar(255) DEFAULT NULL,
  `tip2` varchar(255) DEFAULT NULL,
  `tip2_time` varchar(255) DEFAULT NULL,
  `tip3` varchar(255) DEFAULT NULL,
  `vip_price` varchar(255) DEFAULT NULL,
  `price` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `card_type_id` (`card_type_id`),
  CONSTRAINT `cards_ibfk_1` FOREIGN KEY (`card_type_id`) REFERENCES `card_types` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of cards
-- ----------------------------
INSERT INTO `cards` VALUES ('1', '1', '2小时', '有效期1天', '仅【天河店】自习室可用', '2小时', '购买后需在60天内激活', '10', '20');
INSERT INTO `cards` VALUES ('2', '1', '4小时', '有效期1天', '仅【白云店】自习室可用', '4小时', '购买后需在60天内激活', '10', '20');
INSERT INTO `cards` VALUES ('3', '2', '一次', '有效期1天', '仅【花都店】自习室可用', '4小时', '购买后需在60天内激活', '10', '20');
INSERT INTO `cards` VALUES ('4', '1', '6小时\r\n', '有效期1天', '仅【荔湾店】自习室可用', '6小时', '购买后需在60天内激活', '10', '20');
INSERT INTO `cards` VALUES ('5', '2', '两次', '有效期1天', '仅【番禺店】自习室可用', '两次', '购买后需在60天内激活', '10', '20');
INSERT INTO `cards` VALUES ('6', '2', '三次', '有效期1天', '仅【从化店】自习室可用', '三次', '购买后需在60天内激活', '10', '20');
INSERT INTO `cards` VALUES ('7', '1', '12小时', '有效期1天', '仅【黄埔店】自习室可用', '6小时', '购买后需在60天内激活', '10', '20');

-- ----------------------------
-- Table structure for card_types
-- ----------------------------
DROP TABLE IF EXISTS `card_types`;
CREATE TABLE `card_types` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `title` varchar(255) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of card_types
-- ----------------------------
INSERT INTO `card_types` VALUES ('1', '时长卡');
INSERT INTO `card_types` VALUES ('2', '次卡');

-- ----------------------------
-- Table structure for notification
-- ----------------------------
DROP TABLE IF EXISTS `notification`;
CREATE TABLE `notification` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL,
  `title` varchar(100) NOT NULL,
  `content` text,
  `status` tinyint(4) DEFAULT '0' COMMENT '0: 未读, 1: 已读',
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of notification
-- ----------------------------
INSERT INTO `notification` VALUES ('1', '1', '对我的', '恶妇', '0', '2024-12-18 14:52:04');

-- ----------------------------
-- Table structure for reservations
-- ----------------------------
DROP TABLE IF EXISTS `reservations`;
CREATE TABLE `reservations` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `seat_id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `reservation_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `user_id` (`user_id`),
  KEY `reservations_ibfk_1` (`seat_id`),
  CONSTRAINT `reservations_ibfk_1` FOREIGN KEY (`seat_id`) REFERENCES `seats` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `reservations_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of reservations
-- ----------------------------

-- ----------------------------
-- Table structure for seats
-- ----------------------------
DROP TABLE IF EXISTS `seats`;
CREATE TABLE `seats` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `store_id` int(11) NOT NULL,
  `seat_name` varchar(10) NOT NULL,
  `occupied` tinyint(1) NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY `store_id` (`store_id`),
  CONSTRAINT `seats_ibfk_1` FOREIGN KEY (`store_id`) REFERENCES `stores` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of seats
-- ----------------------------
INSERT INTO `seats` VALUES ('1', '1', 'A1', '0');
INSERT INTO `seats` VALUES ('2', '1', 'A2', '0');
INSERT INTO `seats` VALUES ('3', '1', 'A3', '1');
INSERT INTO `seats` VALUES ('4', '2', 'B1', '0');
INSERT INTO `seats` VALUES ('5', '3', 'C1', '0');
INSERT INTO `seats` VALUES ('6', '4', 'D1', '0');
INSERT INTO `seats` VALUES ('7', '5', 'E1', '0');
INSERT INTO `seats` VALUES ('8', '6', 'F1', '0');

-- ----------------------------
-- Table structure for stores
-- ----------------------------
DROP TABLE IF EXISTS `stores`;
CREATE TABLE `stores` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `address` varchar(255) NOT NULL,
  `start_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `store_img` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of stores
-- ----------------------------
INSERT INTO `stores` VALUES ('1', '天河自习室', '天河区', '9:00-18:00', 'http://localhost:8081/api/images/1.jpg');
INSERT INTO `stores` VALUES ('2', '白云自习室', '白云区', '9:00-18:00', 'http://localhost:8081/api/images/2.jpg');
INSERT INTO `stores` VALUES ('3', '花都自习室', '花都区', '9:00-18:00', 'http://localhost:8081/api/images/3.jpg');
INSERT INTO `stores` VALUES ('4', '荔湾自习室', '荔湾区', '9:00-18:00', 'http://localhost:8081/api/images/4.jpg');
INSERT INTO `stores` VALUES ('5', '番禺自习室', '番禺区', '9:00-18:00', 'http://localhost:8081/api/images/5.jpg');
INSERT INTO `stores` VALUES ('6', '从化自习室', '从化区', '9:00-18:00', 'http://localhost:8081/api/images/6.jpg');

-- ----------------------------
-- Table structure for store_detail
-- ----------------------------
DROP TABLE IF EXISTS `store_detail`;
CREATE TABLE `store_detail` (
  `id` int(11) NOT NULL,
  `store_id` int(11) DEFAULT NULL,
  `open_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  ` close_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `store_id` (`store_id`),
  CONSTRAINT `store_detail_ibfk_1` FOREIGN KEY (`store_id`) REFERENCES `stores` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of store_detail
-- ----------------------------
INSERT INTO `store_detail` VALUES ('1', '1', '9:00', '18:00', '环境优雅，设施齐全，适合专心学习。');
INSERT INTO `store_detail` VALUES ('2', '2', '9:00', '18:00', '环境优雅，设施齐全，适合专心学习。');
INSERT INTO `store_detail` VALUES ('3', '3', '9:00', '18:00', '环境优雅，设施齐全，适合专心学习。');
INSERT INTO `store_detail` VALUES ('4', '4', '9:00', '18:00', '环境优雅，设施齐全，适合专心学习。');
INSERT INTO `store_detail` VALUES ('5', '5', '9:00', '18:00', '环境优雅，设施齐全，适合专心学习。');
INSERT INTO `store_detail` VALUES ('6', '6', '9:00', '18:00', '环境优雅，设施齐全，适合专心学习。');

-- ----------------------------
-- Table structure for study_card_order
-- ----------------------------
DROP TABLE IF EXISTS `study_card_order`;
CREATE TABLE `study_card_order` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_name` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `card_name` varchar(255) NOT NULL,
  `duration` varchar(11) NOT NULL COMMENT 'Duration in hours',
  `price` decimal(10,2) NOT NULL,
  `purchase_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `status` varchar(50) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of study_card_order
-- ----------------------------
INSERT INTO `study_card_order` VALUES ('12', 'cx1', '时长卡', '2小时', '10.00', '2024-12-20 03:47:52', '未使用');

-- ----------------------------
-- Table structure for study_record
-- ----------------------------
DROP TABLE IF EXISTS `study_record`;
CREATE TABLE `study_record` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL,
  `start_time` timestamp NOT NULL,
  `end_time` timestamp NULL DEFAULT NULL,
  `duration` int(11) DEFAULT NULL COMMENT '学习时长（分钟）',
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of study_record
-- ----------------------------

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL,
  `nickname` varchar(50) DEFAULT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `email` varchar(50) DEFAULT NULL,
  `birthdate` date DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES ('1', 'chenxuan', '4297f44b13955235245b2497399d7a93', '陈轩', '13380056804', '3161968887@qq.com', null, null);
INSERT INTO `user` VALUES ('2', 'zt', '4297f44b13955235245b2497399d7a93', '邹彤', '12312123', '123123123', null, null);
INSERT INTO `user` VALUES ('5', 'cx', '4297f44b13955235245b2497399d7a93', '陈轩', '13380056804', '3161968887@qq.com', '2024-12-20', '北京市-北京市-东城区');
INSERT INTO `user` VALUES ('6', 'cx1', '4297f44b13955235245b2497399d7a93', '陈轩', '13380056804', '3161968887@qq.com', '2024-12-20', '北京市-北京市-东城区');

-- ----------------------------
-- View structure for v_cards
-- ----------------------------
DROP VIEW IF EXISTS `v_cards`;
CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_cards` AS select `cards`.`id` AS `id`,`cards`.`card_type_id` AS `card_type_id`,`cards`.`card_time` AS `card_time`,`cards`.`tip1` AS `tip1`,`cards`.`tip2` AS `tip2`,`cards`.`tip2_time` AS `tip2_time`,`cards`.`tip3` AS `tip3`,`cards`.`vip_price` AS `vip_price`,`cards`.`price` AS `price`,`card_types`.`title` AS `title` from (`cards` join `card_types` on((`cards`.`card_type_id` = `card_types`.`id`))) ;

-- ----------------------------
-- View structure for v_seats
-- ----------------------------
DROP VIEW IF EXISTS `v_seats`;
CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_seats` AS select `stores`.`name` AS `name`,`seats`.`seat_name` AS `seat_name`,`seats`.`occupied` AS `occupied`,`seats`.`store_id` AS `store_id`,`seats`.`id` AS `id` from (`stores` join `seats` on((`seats`.`store_id` = `stores`.`id`))) ;

-- ----------------------------
-- View structure for v_store
-- ----------------------------
DROP VIEW IF EXISTS `v_store`;
CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_store` AS select `stores`.`name` AS `name`,`stores`.`address` AS `address`,`stores`.`store_img` AS `store_img`,`store_detail`.`store_id` AS `store_id`,`store_detail`.`open_time` AS `open_time`,`store_detail`.` close_time` AS `close_time`,`store_detail`.`description` AS `description` from (`stores` join `store_detail` on((`store_detail`.`store_id` = `stores`.`id`))) ;
>>>>>>> 96e7567 (first commit)
