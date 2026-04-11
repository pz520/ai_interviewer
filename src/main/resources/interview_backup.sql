-- MySQL dump 10.13  Distrib 5.7.19, for Win64 (x86_64)
--
-- Host: localhost    Database: interview
-- ------------------------------------------------------
-- Server version	5.7.19

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `career`
--

DROP TABLE IF EXISTS `career`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `career` (
  `uuid` varchar(50) CHARACTER SET utf8mb4 NOT NULL,
  `career_name` varchar(100) CHARACTER SET utf8mb4 NOT NULL,
  `introduction` varchar(255) CHARACTER SET utf8mb4 NOT NULL,
  `task` varchar(255) CHARACTER SET utf8mb4 NOT NULL,
  PRIMARY KEY (`uuid`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `career`
--

LOCK TABLES `career` WRITE;
/*!40000 ALTER TABLE `career` DISABLE KEYS */;
INSERT INTO `career` VALUES ('20497849-1702-11f1-9213-23e2077a4f1e','Java后端开发工程师','负责公司核心业务系统的后端开发，参与高并发分布式系统架构设计','1. 参与需求评审，完成系统设计文档编写\n2. 负责Java后端代码开发，保证代码质量\n3. 解决线上系统问题，系统性能优化\n4. 配合测试完成功能测试，修复bug'),('20497e97-1702-11f1-9213-23e2077a4f1e','Python后端开发工程师','负责AI服务平台的后端开发，参与机器学习模型的服务化部署','1. 开发维护Python后端服务\n2. 参与系统架构设计和技术选型\n3. 优化系统性能，保证服务稳定性\n4. 编写技术文档，配合团队完成项目交付'),('20497fbf-1702-11f1-9213-23e2077a4f1e','前端开发工程师','负责公司产品的前端开发，参与PC端和移动端页面构建','1. 负责项目前端代码编写和调试\n2. 配合UI设计师实现页面效果\n3. 优化前端性能，提升用户体验\n4. 解决不同浏览器兼容性问题'),('20498038-1702-11f1-9213-23e2077a4f1e','算法工程师','负责机器学习算法的研发和优化，参与AI模型训练和调优','1. 负责算法模型的设计和开发\n2. 处理和分析数据，特征工程\n3. 模型训练、评估和优化\n4. 跟踪前沿算法，技术调研和落地'),('20498095-1702-11f1-9213-23e2077a4f1e','大数据开发工程师','负责大数据平台开发，参与数据仓库建设和数据处理','1. 负责大数据平台组件开发和维护\n2. 数据清洗、转换和存储\n3. 离线/实时数据任务开发\n4. 数据质量监控和优化'),('204980fa-1702-11f1-9213-23e2077a4f1e','测试开发工程师','负责自动化测试框架开发，参与质量保障体系建设','1. 开发自动化测试工具和框架\n2. 编写和执行测试用例\n3. 跟踪缺陷并推动解决\n4. 参与CI/CD流程建设'),('2049814a-1702-11f1-9213-23e2077a4f1e','运维开发工程师','负责运维平台开发，参与系统监控和自动化运维','1. 开发运维自动化工具和平台\n2. 参与系统部署和监控\n3. 处理线上故障，保障系统稳定\n4. 优化运维流程，提升效率'),('20498182-1702-11f1-9213-23e2077a4f1e','嵌入式开发工程师','负责嵌入式系统开发，参与物联网设备研发','1. 负责嵌入式软件设计和开发\n2. 驱动程序开发和调试\n3. 系统性能优化和问题定位\n4. 编写相关技术文档'),('204981c2-1702-11f1-9213-23e2077a4f1e','数据库管理员','负责数据库管理和优化，参与数据架构设计','1. 负责数据库日常运维和管理\n2. SQL优化和性能调优\n3. 数据备份和恢复策略制定\n4. 数据库监控和故障处理'),('204981fc-1702-11f1-9213-23e2077a4f1e','网络安全工程师','负责网络安全防护，参与安全体系建设','1. 负责安全风险评估和漏洞扫描\n2. 安全事件的应急响应和处理\n3. 安全策略制定和优化\n4. 安全技术研究和应用');
/*!40000 ALTER TABLE `career` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `comment`
--

DROP TABLE IF EXISTS `comment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `comment` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `post_id` int(11) NOT NULL COMMENT '帖子ID',
  `user_id` varchar(50) NOT NULL COMMENT '评论者ID',
  `parent_id` int(11) DEFAULT NULL COMMENT '父评论ID(回复)',
  `content` text NOT NULL COMMENT '内容',
  `like_count` int(11) DEFAULT '0' COMMENT '点赞数',
  `status` tinyint(4) DEFAULT '1' COMMENT '状态 1正常 0删除',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_post_id` (`post_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COMMENT='评论表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `comment`
--

LOCK TABLES `comment` WRITE;
/*!40000 ALTER TABLE `comment` DISABLE KEYS */;
INSERT INTO `comment` VALUES (1,3,'1',NULL,'一键三连了',0,1,'2026-03-21 14:59:43');
/*!40000 ALTER TABLE `comment` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `favorite`
--

DROP TABLE IF EXISTS `favorite`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `favorite` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` varchar(50) NOT NULL,
  `post_id` int(11) NOT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_post` (`user_id`,`post_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='收藏记录表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `favorite`
--

LOCK TABLES `favorite` WRITE;
/*!40000 ALTER TABLE `favorite` DISABLE KEYS */;
/*!40000 ALTER TABLE `favorite` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `interview_record`
--

DROP TABLE IF EXISTS `interview_record`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `interview_record` (
  `id` varchar(50) NOT NULL COMMENT '记录ID',
  `user_name` varchar(100) DEFAULT NULL COMMENT '用户姓名',
  `phone` varchar(11) DEFAULT NULL COMMENT '手机号',
  `interview_id` varchar(50) DEFAULT NULL COMMENT '面试ID',
  `user_id` varchar(50) DEFAULT NULL COMMENT '用户ID',
  `ai_session_id` varchar(50) DEFAULT NULL COMMENT 'AI会话ID',
  `init_data` json DEFAULT NULL COMMENT '初始化配置',
  `eval_data` json DEFAULT NULL COMMENT '雷达图结果',
  `speech_analysis` json DEFAULT NULL COMMENT '语音分析',
  `fusion_data` json DEFAULT NULL COMMENT '情绪画像',
  `hire_probability` decimal(4,3) DEFAULT NULL COMMENT '录取概率',
  `challenge_progress` decimal(4,3) DEFAULT NULL COMMENT '挑战进度',
  `hint` text COMMENT '提问提示',
  `overall_rating` varchar(10) DEFAULT NULL COMMENT '整体评级',
  `strengths` json DEFAULT NULL COMMENT '优势列表',
  `weaknesses` json DEFAULT NULL COMMENT '劣势列表',
  `improvement_plan` json DEFAULT NULL COMMENT '改进建议',
  `summary` text COMMENT '总结',
  `emotion_time_line` json DEFAULT NULL COMMENT '情绪时间线',
  `start_time` datetime DEFAULT NULL COMMENT '开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '结束时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `status` tinyint(4) DEFAULT '1' COMMENT '状态：0-无效 1-有效',
  `pass_probability` varchar(55) DEFAULT NULL,
  `question_analysis` json DEFAULT NULL,
  `radar_scores` json DEFAULT NULL,
  `position` varchar(55) DEFAULT NULL,
  `overall_score` decimal(10,0) DEFAULT NULL,
  `panel` varchar(20) DEFAULT NULL,
  `lang` varchar(20) DEFAULT NULL,
  `challenge_difficulty` varchar(20) DEFAULT NULL,
  `track_coverage` text COMMENT '知识点覆盖情况',
  `coverage_radar` text COMMENT '各模块雷达图分数',
  `question_trace` text COMMENT '题目追踪记录',
  `benchmark_analysis` text COMMENT '能力对标分析',
  `technical_accuracy` varchar(255) DEFAULT NULL COMMENT '技术准确性评价',
  `knowledge_depth` varchar(255) DEFAULT NULL COMMENT '知识深度评价',
  `role_match` varchar(255) DEFAULT NULL COMMENT '岗位匹配度评价',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='面试记录表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `interview_record`
--

LOCK TABLES `interview_record` WRITE;
/*!40000 ALTER TABLE `interview_record` DISABLE KEYS */;
INSERT INTO `interview_record` VALUES ('0115413c-9b6d-4a7e-b5e0-5b711d2e5bd9','zhangsan',NULL,'iv_20240315_012',NULL,NULL,NULL,'{\"logic\": 71.7, \"fluency\": 71, \"accuracy\": 71.7, \"professionalism\": 61.7, \"stress_resistance\": 76.7}',NULL,NULL,0.850,NULL,NULL,'A','[\"具备扎实的高并发系统实战经验，能清晰量化项目成果（如P99优化）\", \"逻辑思维清晰，问题分析与方案阐述结构化、有条理\", \"抗压能力良好，在追问下能保持回答的流畅与稳定\"]','[\"技术细节阐述深度不足，对底层机制（如锁续期）掌握不够透彻\", \"知识体系存在局部薄弱点，对高级概念或最佳实践理解有限\", \"表达有时过于侧重结果描述，对方案权衡与选型依据解释不足\"]','[\"深入学习分布式锁原理：精读Redisson源码，理解Watchdog自动续期机制，并动手实现一个简易的分布式锁。\", \"加强技术方案深度阐述能力：针对每个项目亮点，预先准备技术选型对比、潜在风险及兜底方案，模拟向资深架构师汇报。\", \"系统补强分布式知识体系：学习分布式事务（如Seata）、CAP理论在业务中的权衡，并通过开源项目（如电商）进行场景化练习。\"]','你拥有出色的项目经验和逻辑表达能力，是团队急需的实战型人才。若能在技术深度上持续钻研，厘清每个方案背后的‘为什么’，职业天花板将显著提升。','{\"tip\": \"眼神坚定、语速平稳、用词专业精准\", \"turn\": 14, \"emoji\": \"?\", \"score_avg\": 91.5, \"timestamp\": \"31:20\", \"elapsed_sec\": 1880.4, \"tension_label\": \"? 专业沉稳\", \"tension_score\": 8, \"video_summary\": {\"frown_pct\": 5, \"smile_avg\": 15, \"blink_rate\": 7, \"high_stress\": false, \"poor_posture\": false, \"posture_slouch_pct\": 0, \"posture_forward_pct\": 55, \"posture_shrugging_pct\": 0}, \"speech_summary\": {\"speed_wpm\": 118, \"energy_level\": \"低\", \"stability_pct\": 94}, \"difficulty_label\": \"高级\", \"difficulty_level\": 4}',NULL,NULL,'2026-04-09 00:01:13',1,NULL,'[{\"question\": \"追问Redis分布式锁的设计细节\", \"key_issue\": \"能说出锁粒度和过期时间，但对锁续期（Watchdog）机制未展开，细节掌握不牢。\", \"performance\": \"一般\", \"accuracy_score\": 75, \"knowledge_level\": \"中级\"}]','{\"logic\": 90, \"fluency\": 85, \"accuracy\": 85, \"professionalism\": 80, \"stress_resistance\": 88}','\"Python 后端\"',86,'一对一','中文','关闭','{\"covered\":{\"数据库与缓存\":[\"SQLAlchemy\",\"Redis\",\"MySQL优化\"]},\"uncovered\":{\"语言核心\":[\"GIL机制\",\"装饰器\",\"元类\",\"生成器/协程\",\"上下文管理器\",\"深浅拷贝\"],\"Web框架\":[\"FastAPI\",\"Django ORM\",\"异步路由\"],\"异步编程\":[\"asyncio事件循环\",\"Task/Future\"],\"性能与部署\":[\"GC与内存管理\",\"Gunicorn/Uvicorn\",\"Celery\",\"Docker\"],\"测试与质量\":[\"pytest\",\"Mock\",\"类型注解\"]},\"rate\":\"3/21\",\"percent\":\"14%\"}','{\"语言底层演进\":{\"asked\":1,\"avg_score\":85.6},\"消息队列\":{\"asked\":0,\"avg_score\":0},\"项目经历\":{\"asked\":0,\"avg_score\":0},\"团队协作\":{\"asked\":0,\"avg_score\":0},\"云原生与可观测性\":{\"asked\":0,\"avg_score\":0},\"故障排查\":{\"asked\":0,\"avg_score\":0},\"DDD与工程架构\":{\"asked\":0,\"avg_score\":0},\"架构演进\":{\"asked\":0,\"avg_score\":0},\"异步编程\":{\"asked\":0,\"avg_score\":0},\"测试与工程化\":{\"asked\":0,\"avg_score\":0},\"压力应对\":{\"asked\":0,\"avg_score\":0},\"语言核心\":{\"asked\":0,\"avg_score\":0},\"网络与安全\":{\"asked\":0,\"avg_score\":0},\"高并发场景\":{\"asked\":0,\"avg_score\":0},\"全球化与多机房\":{\"asked\":0,\"avg_score\":0},\"代码设计\":{\"asked\":0,\"avg_score\":0},\"性能与部署\":{\"asked\":0,\"avg_score\":0},\"数据结构与算法\":{\"asked\":0,\"avg_score\":0},\"数据库与缓存\":{\"asked\":0,\"avg_score\":0},\"AI原生后端\":{\"asked\":0,\"avg_score\":0},\"Web框架\":{\"asked\":0,\"avg_score\":0},\"AI架构场景\":{\"asked\":0,\"avg_score\":0},\"系统设计\":{\"asked\":0,\"avg_score\":0},\"设计模式\":{\"asked\":0,\"avg_score\":0},\"成长与规划\":{\"asked\":0,\"avg_score\":0}}','[{\"id\":\"q_python_语言底层演进_20_004\",\"module\":\"语言底层演进\",\"score\":85.6,\"difficulty\":\"mid\"}]','{\"overall_level\":\"? 综合能力超过约 90% 的候选人，达到资深工程师水平\",\"percentile\":90,\"module_positions\":[{\"module\":\"语言底层演进\",\"score\":85.6,\"position\":\"? 达到中级标准\"}],\"growth_tips\":[],\"dimension_comparison\":{\"accuracy\":{\"score\":85.0,\"level\":\"中级\",\"senior_standard\":90,\"gap_to_senior\":5.0},\"professionalism\":{\"score\":80.0,\"level\":\"中级\",\"senior_standard\":88,\"gap_to_senior\":8.0},\"logic\":{\"score\":90.0,\"level\":\"资深\",\"senior_standard\":88,\"gap_to_senior\":0},\"fluency\":{\"score\":85.0,\"level\":\"资深\",\"senior_standard\":82,\"gap_to_senior\":0},\"stress_resistance\":{\"score\":88.0,\"level\":\"资深\",\"senior_standard\":80,\"gap_to_senior\":0}}}','方案方向正确，能运用主流技术栈解决典型问题，但部分实现细节描述不够精确。','具备中级工程师的实践经验，但对技术原理和高级特性（如分布式锁续期）的深入理解有待加强。',NULL),('14940a55-a0f9-4d22-88bd-5550ef73336a','zhangsan','13800138000','test_interview_1773475014544','test_user_001','test_ai_001',NULL,'{\"logic\": 75, \"fluency\": 80, \"accuracy\": 70, \"professionalism\": 65, \"stress_resistance\": 75}',NULL,NULL,0.600,NULL,NULL,'B','[\"表达流畅，沟通清晰\", \"逻辑思维尚可，能组织回答\", \"具备一定的抗压能力，面试中表现稳定\"]','[\"技术回答内容空泛，缺乏具体细节和深度\", \"专业度不足，未能体现扎实的技术功底和项目经验\", \"知识广度或深度有待加强，难以支撑复杂问题\"]','[\"深化技术细节：针对简历中的技术栈（如Python框架、数据库），选择1-2个核心点（如Django ORM原理、异步编程），通过阅读源码、官方文档和撰写技术博客来深入理解，并在模拟面试中练习用具体案例阐述。\", \"结构化项目表述：使用STAR法则重构项目经验描述，重点准备一个能体现技术深度、解决复杂问题的项目，明确个人角色、技术决策、遇到的挑战、解决方案及可量化的成果（如性能提升百分比）。\", \"专项知识广度拓展：根据目标岗位要求，补充学习如高并发处理、分布式系统基础、缓存策略、API设计等知识，并通过小型实践项目或LeetCode系统设计题来练习应用，形成自己的技术观点。\"]','你具备良好的沟通基础和逻辑潜力，但技术深度是当前瓶颈。请将‘知道’转化为‘深入理解并能够阐述’，聚焦细节、深挖原理，你的竞争力将大幅提升。继续努力！','{\"tip\": \"幽默回应、气氛轻松、控场能力强\", \"turn\": 12, \"emoji\": \"?\", \"score_avg\": 94, \"timestamp\": \"26:10\", \"elapsed_sec\": 1570.3, \"tension_label\": \"? 游刃有余\", \"tension_score\": 2, \"video_summary\": {\"frown_pct\": 0, \"smile_avg\": 70, \"blink_rate\": 5, \"high_stress\": false, \"poor_posture\": false, \"posture_slouch_pct\": 0, \"posture_forward_pct\": 50, \"posture_shrugging_pct\": 0}, \"speech_summary\": {\"speed_wpm\": 120, \"energy_level\": \"中\", \"stability_pct\": 96}, \"difficulty_label\": \"简单\", \"difficulty_level\": 1}',NULL,NULL,'2026-03-14 15:56:55',1,NULL,NULL,NULL,'python后端开发师',60,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),('34bb48ca-42ff-49a5-8584-0c7cbb41f54d','zhangsan',NULL,'iv_20240315_011','zhangsan',NULL,NULL,'{\"logic\": 71.7, \"fluency\": 71, \"accuracy\": 71.7, \"professionalism\": 61.7, \"stress_resistance\": 76.7}',NULL,NULL,0.600,NULL,NULL,'B','[\"具备高并发场景下的实战经验与问题解决能力，能运用Redis、消息队列等技术进行系统优化。\", \"在状态良好时，逻辑清晰，能用数据量化成果，抗压能力表现稳定。\"]','[\"知识深度与系统性不足，对底层原理（如操作系统内存管理）理解薄弱，导致回答跑题或无法触及核心。\", \"沟通表达不稳定，开场过于简略，且在压力下可能重复已有答案，未能针对性回应新问题。\"]','[\"深化底层原理学习：系统学习操作系统（重点进程/内存管理）和Python CPython解释器相关机制。可通过阅读《操作系统导论》、Python源码剖析相关文章，并动手写代码验证fork、内存分配等行为。\", \"加强技术表达的深度与广度：练习在介绍项目时，不仅讲‘做了什么’，更要讲‘为什么这么做’以及‘背后的权衡与原理’。针对每个已用技术（如Redis），深入其核心设计与实现，形成知识体系。\", \"进行模拟面试与复盘：针对系统设计、底层原理类题目进行专项练习。回答时先确认问题核心，避免答非所问。对每次练习进行录音复盘，重点改进逻辑结构和切入点的准确性。\"]','你拥有宝贵的实战经验与解决问题的潜力，这是你的基石。但技术之路欲行更远，需在深度上刻苦钻研。补齐底层原理的短板，让你的经验更具说服力，未来必能承担更核心的职责。','[{\"tip\": \"微笑充分、声音沉稳、体态积极\", \"turn\": 1, \"emoji\": \"?\", \"score_avg\": 0, \"timestamp\": \"02:55\", \"elapsed_sec\": 175.8, \"tension_label\": \"? 极度自信\", \"tension_score\": 0, \"video_summary\": {\"frown_pct\": 0, \"smile_avg\": 0, \"blink_rate\": 0, \"high_stress\": false, \"poor_posture\": false, \"posture_slouch_pct\": 0, \"posture_forward_pct\": 0, \"posture_shrugging_pct\": 0}, \"speech_summary\": {\"speed_wpm\": 0, \"energy_level\": \"\", \"stability_pct\": -1}, \"difficulty_label\": \"热身\", \"difficulty_level\": 1}]',NULL,NULL,'2026-04-08 11:12:11',1,NULL,'[{\"question\": \"请做自我介绍并介绍项目。\", \"key_issue\": \"回答过于简略，未能主动、结构化地展示技术细节与个人价值。\", \"performance\": \"薄弱\", \"accuracy_score\": 60, \"knowledge_level\": \"初级\"}, {\"question\": \"详述项目中的技术挑战与解决方案。\", \"key_issue\": \"逻辑清晰，方案具体，能用数据和结果量化工作成果，展现了良好的业务抽象能力。\", \"performance\": \"优秀\", \"accuracy_score\": 90, \"knowledge_level\": \"中级\"}, {\"question\": \"分析多进程fork导致的内存碎片对稳定性的影响。\", \"key_issue\": \"完全跑题，重复之前答案，未理解问题核心，暴露出底层知识短板。\", \"performance\": \"薄弱\", \"accuracy_score\": 65, \"knowledge_level\": \"初级\"}]','{\"logic\": 71.7, \"fluency\": 71, \"accuracy\": 71.7, \"professionalism\": 61.7, \"stress_resistance\": 76.7}','\"Python 后端\"',70,'一对一','中文','关闭','{\"covered\":{\"语言核心\":[\"GIL机制\"],\"Web框架\":[\"FastAPI\"],\"数据库与缓存\":[\"SQLAlchemy\",\"Redis\",\"MySQL优化\"],\"性能与部署\":[\"Docker\"]},\"uncovered\":{\"语言核心\":[\"装饰器\",\"元类\",\"生成器/协程\",\"上下文管理器\",\"深浅拷贝\"],\"Web框架\":[\"Django ORM\",\"异步路由\"],\"异步编程\":[\"asyncio事件循环\",\"Task/Future\"],\"性能与部署\":[\"GC与内存管理\",\"Gunicorn/Uvicorn\",\"Celery\"],\"测试与质量\":[\"pytest\",\"Mock\",\"类型注解\"]},\"rate\":\"6/21\",\"percent\":\"29%\"}','{\"高并发场景\":{\"asked\":3,\"avg_score\":70.5},\"数据库与缓存\":{\"asked\":0,\"avg_score\":0},\"数据结构与算法\":{\"asked\":0,\"avg_score\":0},\"设计模式\":{\"asked\":0,\"avg_score\":0},\"语言核心\":{\"asked\":0,\"avg_score\":0},\"架构演进\":{\"asked\":0,\"avg_score\":0},\"代码设计\":{\"asked\":0,\"avg_score\":0},\"消息队列\":{\"asked\":0,\"avg_score\":0},\"DDD与工程架构\":{\"asked\":0,\"avg_score\":0},\"AI原生后端\":{\"asked\":0,\"avg_score\":0},\"Web框架\":{\"asked\":0,\"avg_score\":0},\"异步编程\":{\"asked\":0,\"avg_score\":0},\"系统设计\":{\"asked\":0,\"avg_score\":0},\"项目经历\":{\"asked\":0,\"avg_score\":0},\"团队协作\":{\"asked\":0,\"avg_score\":0},\"云原生与可观测性\":{\"asked\":0,\"avg_score\":0},\"性能与部署\":{\"asked\":0,\"avg_score\":0},\"故障排查\":{\"asked\":0,\"avg_score\":0},\"测试与工程化\":{\"asked\":0,\"avg_score\":0},\"全球化与多机房\":{\"asked\":0,\"avg_score\":0},\"成长与规划\":{\"asked\":0,\"avg_score\":0},\"语言底层演进\":{\"asked\":0,\"avg_score\":0},\"压力应对\":{\"asked\":0,\"avg_score\":0},\"网络与安全\":{\"asked\":0,\"avg_score\":0},\"AI架构场景\":{\"asked\":0,\"avg_score\":0}}','[{\"id\":\"q_python_高并发场景_0_007\",\"module\":\"高并发场景\",\"score\":54.0,\"difficulty\":\"mid\"},{\"id\":\"q_python_高并发场景_0_008\",\"module\":\"高并发场景\",\"score\":89.6,\"difficulty\":\"mid\"},{\"id\":\"q_python_高并发场景_0_009\",\"module\":\"高并发场景\",\"score\":68.0,\"difficulty\":\"mid\"}]','{\"overall_level\":\"? 综合能力处于初中级水平（超过约 45% 的候选人），提升空间很大\",\"percentile\":45,\"module_positions\":[{\"module\":\"高并发场景\",\"score\":70.5,\"position\":\"? 低于中级标准，建议重点复习\"}],\"growth_tips\":[\"重点攻克【高并发场景】模块\"],\"dimension_comparison\":{\"accuracy\":{\"score\":71.7,\"level\":\"初级\",\"senior_standard\":90,\"gap_to_senior\":18.3},\"professionalism\":{\"score\":61.7,\"level\":\"初级\",\"senior_standard\":88,\"gap_to_senior\":26.3},\"logic\":{\"score\":71.7,\"level\":\"初级\",\"senior_standard\":88,\"gap_to_senior\":16.3},\"fluency\":{\"score\":71.0,\"level\":\"中级\",\"senior_standard\":82,\"gap_to_senior\":11.0},\"stress_resistance\":{\"score\":76.7,\"level\":\"中级\",\"senior_standard\":80,\"gap_to_senior\":3.3}}}','在熟悉的业务场景下技术方案准确，但涉及底层原理时准确性显著下降。','停留在应用层技术栈使用，对操作系统、语言运行时等底层知识掌握不足。',NULL),('46fe061b-0b25-4c06-81d1-ea563e30544e','zhangsan',NULL,'iv_20240315_008','zhangsan',NULL,NULL,'{\"logic\": 71.7, \"fluency\": 71, \"accuracy\": 71.7, \"professionalism\": 61.7, \"stress_resistance\": 76.7}',NULL,NULL,0.300,NULL,NULL,'C','[\"具备一定的项目实践经验，能流畅描述项目背景、职责、技术方案与成果。\", \"在高压面试环境下，表达相对流畅，能保持一定的逻辑性。\"]','[\"知识深度与系统性不足，对底层原理（如操作系统内存管理）理解薄弱，导致回答跑题或无法触及核心。\", \"沟通表达不稳定，开场过于简略，且在压力下可能重复已有答案，未能针对性回应新问题。\"]','\"[\\\"深入学习核心机制：针对GIL、内存管理等Python核心话题，不仅要知道‘是什么’和‘怎么用’，更要通过阅读官方文档、优质技术博客（如Real Python）及CPython相关源码片段，搞懂‘为什么’和‘如何实现’。\\\",\\\"刻意练习深度表达：在准备面试或日常学习中，针对每个技术点尝试用‘观点-解释-示例/细节’的结构进行阐述。例如，解释GIL时，应能说明其存在原因、具体工作原理、对性能的影响及应对策略。\\\",\\\"构建知识体系与项目复盘：系统梳理Python知识图谱，并发编程、网络编程、性能优化等模块需补充底层原理。同时，深入复盘过往项目，明确自己在其中解决的具体技术难题、使用的工具链及做出的设计决策，以便在面试中具体呈现。\\\"]\"','\"你展现了稳定的临场心态和基本的技术框架认知，这是很好的基础。但当前的技术表达深度严重不足，难以支撑中高级岗位的要求。请正视短板，沉下心来深入原理与源码，并刻意训练结构化表达，你的潜力才能被真正看见。\"','{\"tip\": \"眼神坚定、语速平稳、用词专业精准\", \"turn\": 14, \"emoji\": \"?\", \"score_avg\": 91.5, \"timestamp\": \"31:20\", \"elapsed_sec\": 1880.4, \"tension_label\": \"? 专业沉稳\", \"tension_score\": 8, \"video_summary\": {\"frown_pct\": 5, \"smile_avg\": 15, \"blink_rate\": 7, \"high_stress\": false, \"poor_posture\": false, \"posture_slouch_pct\": 0, \"posture_forward_pct\": 55, \"posture_shrugging_pct\": 0}, \"speech_summary\": {\"speed_wpm\": 118, \"energy_level\": \"低\", \"stability_pct\": 94}, \"difficulty_label\": \"高级\", \"difficulty_level\": 4}',NULL,NULL,'2026-04-08 10:26:50',1,NULL,'[{\"question\": \"请做自我介绍并介绍项目。\", \"key_issue\": \"回答过于简略，未能主动、结构化地展示技术细节与个人价值。\", \"performance\": \"薄弱\", \"accuracy_score\": 60, \"knowledge_level\": \"初级\"}, {\"question\": \"详述项目中的技术挑战与解决方案。\", \"key_issue\": \"逻辑清晰，方案具体，能用数据和结果量化工作成果，展现了良好的业务抽象能力。\", \"performance\": \"优秀\", \"accuracy_score\": 90, \"knowledge_level\": \"中级\"}, {\"question\": \"分析多进程fork导致的内存碎片对稳定性的影响。\", \"key_issue\": \"完全跑题，重复之前答案，未理解问题核心，暴露出底层知识短板。\", \"performance\": \"薄弱\", \"accuracy_score\": 65, \"knowledge_level\": \"初级\"}]','{\"logic\": 71.7, \"fluency\": 71, \"accuracy\": 71.7, \"professionalism\": 61.7, \"stress_resistance\": 76.7}','\"Python 后端\"',52,'一对一','中文','关闭',NULL,NULL,NULL,NULL,NULL,NULL,NULL),('90f601cf-9caa-4791-b901-f38fdb10986f','zhangsan',NULL,'iv_20260409_203514_zhangsan',NULL,NULL,NULL,'{\"logic\": 35, \"fluency\": 35, \"accuracy\": 45, \"professionalism\": 32.5, \"stress_resistance\": 70}',NULL,NULL,0.050,NULL,NULL,'D','[\"具备一定的抗压能力，在追问下未表现出明显慌乱\", \"有高并发系统（如秒杀）的实战项目经验，能列举具体优化指标\", \"能结合项目经验提出技术方案（如多进程、共享内存）\"]','[\"技术回答严重偏离问题核心，答非所问\", \"对基础原理（如GIL）理解肤浅，缺乏准确表述\", \"沟通表达逻辑混乱，未能有效展示技术细节\"]','[\"夯实基础原理：立即系统学习Python核心机制，如GIL、内存管理、描述符等。建议阅读《Fluent Python》并针对每个概念撰写自己的理解笔记和示例代码。\", \"练习精准回答问题：针对技术问题，采用‘复述问题-给出核心定义-展开细节-举例说明’的结构进行刻意练习。可找同伴模拟面试并录音复盘。\", \"深化项目表述：重新梳理个人项目，针对每个技术选型（如为何用Redis锁）准备‘原理-优劣-对比-实践坑’四层叙述结构，避免泛泛而谈。\"]','你拥有抗压能力和项目经历这两块璞玉，但当前被薄弱的基础和混乱的表达严重拖累。请正视差距，从‘准确理解一个概念’开始扎实重建，你的实战经验未来才能真正闪光。','[{\"tip\": \"微笑充分、声音沉稳、体态积极\", \"turn\": 1, \"emoji\": \"?\", \"score_avg\": 0, \"timestamp\": \"00:43\", \"elapsed_sec\": 43.2, \"tension_label\": \"? 极度自信\", \"tension_score\": 0, \"video_summary\": {\"frown_pct\": 0, \"smile_avg\": 0, \"blink_rate\": 0, \"high_stress\": false, \"poor_posture\": false, \"posture_slouch_pct\": 0, \"posture_forward_pct\": 0, \"posture_shrugging_pct\": 0}, \"speech_summary\": {\"speed_wpm\": 0, \"energy_level\": \"\", \"stability_pct\": -1}, \"difficulty_label\": \"热身\", \"difficulty_level\": 1}, {\"tip\": \"微笑充分、声音沉稳、体态积极\", \"turn\": 2, \"emoji\": \"?\", \"score_avg\": 50, \"timestamp\": \"00:54\", \"elapsed_sec\": 54.3, \"tension_label\": \"? 极度自信\", \"tension_score\": 0, \"video_summary\": {\"frown_pct\": 0, \"smile_avg\": 0, \"blink_rate\": 0, \"high_stress\": false, \"poor_posture\": false, \"posture_slouch_pct\": 0, \"posture_forward_pct\": 0, \"posture_shrugging_pct\": 0}, \"speech_summary\": {\"speed_wpm\": 0, \"energy_level\": \"\", \"stability_pct\": -1}, \"difficulty_label\": \"入门\", \"difficulty_level\": 2}]',NULL,NULL,'2026-04-09 20:35:14',1,NULL,'[{\"question\": \"自我介绍与Python经验\", \"key_issue\": \"回答过于简略，未利用开场展示技术亮点或项目深度。\", \"performance\": \"一般\", \"accuracy_score\": 60, \"knowledge_level\": \"初级\"}, {\"question\": \"解释Python GIL机制的限制\", \"key_issue\": \"完全回避问题核心，转而背诵项目经历，显示对GIL缺乏基本理解。\", \"performance\": \"薄弱\", \"accuracy_score\": 30, \"knowledge_level\": \"初级\"}, {\"question\": \"多进程共享内存实现与数据同步代价\", \"key_issue\": \"未直接回答实现细节，延续上题答非所问的模式，暴露知识盲区。\", \"performance\": \"薄弱\", \"accuracy_score\": 30, \"knowledge_level\": \"初级\"}]','{\"logic\": 35, \"fluency\": 35, \"accuracy\": 45, \"professionalism\": 32.5, \"stress_resistance\": 70}','Python 后端',44,'一对一','中文','关闭','{\"covered\":{\"语言核心\":[\"GIL机制\"],\"Web框架\":[\"FastAPI\"],\"数据库与缓存\":[\"SQLAlchemy\",\"Redis\",\"MySQL优化\"],\"性能与部署\":[\"Docker\"]},\"uncovered\":{\"语言核心\":[\"装饰器\",\"元类\",\"生成器/协程\",\"上下文管理器\",\"深浅拷贝\"],\"Web框架\":[\"Django ORM\",\"异步路由\"],\"异步编程\":[\"asyncio事件循环\",\"Task/Future\"],\"性能与部署\":[\"GC与内存管理\",\"Gunicorn/Uvicorn\",\"Celery\"],\"测试与质量\":[\"pytest\",\"Mock\",\"类型注解\"]},\"rate\":\"6/21\",\"percent\":\"29%\"}','{\"故障排查\":{\"asked\":2,\"avg_score\":43.5},\"性能与部署\":{\"asked\":0,\"avg_score\":0},\"团队协作\":{\"asked\":0,\"avg_score\":0},\"网络与安全\":{\"asked\":0,\"avg_score\":0},\"代码设计\":{\"asked\":0,\"avg_score\":0},\"云原生与可观测性\":{\"asked\":0,\"avg_score\":0},\"语言底层演进\":{\"asked\":0,\"avg_score\":0},\"AI原生后端\":{\"asked\":0,\"avg_score\":0},\"压力应对\":{\"asked\":0,\"avg_score\":0},\"全球化与多机房\":{\"asked\":0,\"avg_score\":0},\"异步编程\":{\"asked\":0,\"avg_score\":0},\"架构演进\":{\"asked\":0,\"avg_score\":0},\"高并发场景\":{\"asked\":0,\"avg_score\":0},\"项目经历\":{\"asked\":0,\"avg_score\":0},\"AI架构场景\":{\"asked\":0,\"avg_score\":0},\"语言核心\":{\"asked\":0,\"avg_score\":0},\"Web框架\":{\"asked\":0,\"avg_score\":0},\"数据结构与算法\":{\"asked\":0,\"avg_score\":0},\"成长与规划\":{\"asked\":0,\"avg_score\":0},\"测试与工程化\":{\"asked\":0,\"avg_score\":0},\"系统设计\":{\"asked\":0,\"avg_score\":0},\"DDD与工程架构\":{\"asked\":0,\"avg_score\":0},\"数据库与缓存\":{\"asked\":0,\"avg_score\":0},\"消息队列\":{\"asked\":0,\"avg_score\":0},\"设计模式\":{\"asked\":0,\"avg_score\":0}}','[{\"id\":\"q_python_故障排查_40_001\",\"module\":\"故障排查\",\"score\":50.0,\"difficulty\":\"mid\"},{\"id\":\"q_python_故障排查_40_002\",\"module\":\"故障排查\",\"score\":37.0,\"difficulty\":\"mid\"}]','{\"overall_level\":\"? 综合能力处于初中级水平（超过约 10% 的候选人），提升空间很大\",\"percentile\":10,\"module_positions\":[{\"module\":\"故障排查\",\"score\":43.5,\"position\":\"? 低于中级标准，建议重点复习\"}],\"growth_tips\":[\"重点攻克【故障排查】模块\"],\"dimension_comparison\":{\"accuracy\":{\"score\":45.0,\"level\":\"初级\",\"senior_standard\":90,\"gap_to_senior\":45.0},\"professionalism\":{\"score\":32.5,\"level\":\"初级\",\"senior_standard\":88,\"gap_to_senior\":55.5},\"logic\":{\"score\":35.0,\"level\":\"初级\",\"senior_standard\":88,\"gap_to_senior\":53.0},\"fluency\":{\"score\":35.0,\"level\":\"初级\",\"senior_standard\":82,\"gap_to_senior\":47.0},\"stress_resistance\":{\"score\":70.0,\"level\":\"中级\",\"senior_standard\":80,\"gap_to_senior\":10.0}}}','技术准确性极低，对GIL等核心概念理解错误，回答与问题无关。','知识深度严重不足，停留在表面术语罗列，无法阐述机制原理。',NULL),('a01608e4-7565-46ec-bbd9-52f9e2c6139c','zhangsan',NULL,'iv_20240315_009','zhangsan',NULL,NULL,'{\"logic\": 71.7, \"fluency\": 71, \"accuracy\": 71.7, \"professionalism\": 61.7, \"stress_resistance\": 76.7}',NULL,NULL,0.700,NULL,NULL,'B','[\"具备高并发场景下的实战经验与问题解决能力，能运用Redis、消息队列等技术进行系统优化。\", \"在状态良好时，逻辑清晰，能用数据量化成果，抗压能力表现稳定。\"]','[\"技术概念理解不准确，回答常偏离问题核心，暴露出基础知识薄弱。\", \"缺乏主动展开和深入分析的能力，回答过于简略，未能展示与经验匹配的技术深度。\"]','\"[\\\"深入学习Python并发编程底层机制：系统学习multiprocessing、asyncio等模块，通过编写Demo理解进程/线程间通信（如Queue、Pipe、共享内存）与同步原语（Lock、Semaphore）的具体实现与适用场景。\\\",\\\"加强技术原理与深度知识积累：针对项目用到的技术（如Redis分布式锁、RabbitMQ消息可靠性），不仅了解应用，还需阅读源码或权威资料理解其底层原理、边界条件与最佳实践。\\\",\\\"刻意练习技术表达与面试沟通：准备一个结构化的自我介绍模板（技术栈+核心项目+价值亮点），针对每个项目深度复盘，能用STAR法则清晰阐述问题、方案、结果与个人思考。\\\"]\"','\"你拥有宝贵的实战经验与清晰的逻辑思维，这是你的核心优势。但在技术深度与沟通展示上仍需加强。建议在深耕原理的同时，学会更自信、更结构化地表达自己。持续精进，未来可期。\"','[{\"tip\": \"微笑充分、声音沉稳、体态积极\", \"turn\": 1, \"emoji\": \"?\", \"score_avg\": 0, \"timestamp\": \"02:55\", \"elapsed_sec\": 175.8, \"tension_label\": \"? 极度自信\", \"tension_score\": 0, \"video_summary\": {\"frown_pct\": 0, \"smile_avg\": 0, \"blink_rate\": 0, \"high_stress\": false, \"poor_posture\": false, \"posture_slouch_pct\": 0, \"posture_forward_pct\": 0, \"posture_shrugging_pct\": 0}, \"speech_summary\": {\"speed_wpm\": 0, \"energy_level\": \"\", \"stability_pct\": -1}, \"difficulty_label\": \"热身\", \"difficulty_level\": 1}]',NULL,NULL,'2026-04-08 10:44:02',1,NULL,'[{\"question\": \"追问Redis分布式锁的设计细节\", \"key_issue\": \"能说出锁粒度和过期时间，但对锁续期（Watchdog）机制未展开，细节掌握不牢。\", \"performance\": \"一般\", \"accuracy_score\": 75, \"knowledge_level\": \"中级\"}]','{\"logic\": 90, \"fluency\": 85, \"accuracy\": 85, \"professionalism\": 80, \"stress_resistance\": 88}','\"Python 后端\"',30,'一对一','中文','关闭',NULL,NULL,NULL,NULL,NULL,NULL,NULL),('bf62427a-2ddc-450f-bd7e-c637ed3c0fd7','测试用户',NULL,'test_interview_1774795509957','test_user_001','test_ai_001',NULL,'{\"logic\": 70, \"fluency\": 75, \"accuracy\": 65, \"professionalism\": 60, \"stress_resistance\": 70}',NULL,NULL,0.300,NULL,NULL,'C','[\"表达较为流畅，沟通无障碍\", \"在压力下能保持基本逻辑，未出现明显慌乱\"]','[\"回答过于简略，缺乏有效展开和解释\", \"知识呈现深度不足，停留在概念名词层面\", \"专业表达和细节阐述能力较弱\"]','[\"针对核心知识点进行深度练习：选择如GIL、垃圾回收、HTTP协议等常见考点，强迫自己用‘是什么-为什么-怎么办’的结构进行口头或书面阐述，并录音复盘，确保能讲清原理、影响和解决方案。\", \"加强‘解释性沟通’训练：在日常技术讨论或学习中，有意识地将结论背后的原因、权衡和上下文补充完整。可尝试向非技术朋友解释技术概念，检验自己能否让对方听懂。\", \"进行模拟面试与反馈收集：寻找同伴或使用在线平台进行高频模拟面试，重点练习将简短答案扩展为有逻辑、有细节的2-3分钟回答，并主动寻求对方对‘是否听懂’、‘细节是否充分’的反馈。\"]','你拥有清晰表达的基础，但技术深度的呈现是当前最大短板。面试是展示而不仅是应答，请将每个问题视为一次微型技术分享，从‘点出名词’升级到‘讲清故事’。扎实准备，刻意练习，潜力可期。','{\"tip\": \"双手抱胸、频繁看天花板、回答简短敷衍\", \"turn\": 13, \"emoji\": \"?\", \"score_avg\": 32.5, \"timestamp\": \"28:35\", \"elapsed_sec\": 1715.8, \"tension_label\": \"? 抵触消极\", \"tension_score\": 65, \"video_summary\": {\"frown_pct\": 40, \"smile_avg\": 0, \"blink_rate\": 15, \"high_stress\": false, \"poor_posture\": true, \"posture_slouch_pct\": 50, \"posture_forward_pct\": 10, \"posture_shrugging_pct\": 45}, \"speech_summary\": {\"speed_wpm\": 90, \"energy_level\": \"低\", \"stability_pct\": 40}, \"difficulty_label\": \"中等\", \"difficulty_level\": 3}',NULL,NULL,'2026-03-29 22:45:10',1,NULL,NULL,NULL,'python后端开发师',80,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),('cfd5c6ea-6500-4e8c-85e9-a5be3770c669','zhangsan',NULL,'iv_20240315_010',NULL,NULL,NULL,'{\"logic\": 70, \"fluency\": 75, \"accuracy\": 65, \"professionalism\": 60, \"stress_resistance\": 70}',NULL,NULL,0.300,NULL,NULL,'C','[\"具备一定的项目实践经验，能流畅描述项目背景、职责、技术方案与成果。\", \"在高压面试环境下，表达相对流畅，能保持一定的逻辑性。\"]','[\"技术概念理解不准确，回答常偏离问题核心，暴露出基础知识薄弱。\", \"缺乏主动展开和深入分析的能力，回答过于简略，未能展示与经验匹配的技术深度。\"]','[\"夯实计算机基础与语言核心原理：系统学习操作系统（进程/线程/锁）、网络、数据库原理。针对Python，精读《Fluent Python》，深入理解GIL、内存管理、描述符等机制，并撰写技术笔记。\", \"建立‘问题-原理-方案’的深度思考习惯：针对每个项目用到的技术（如Redis锁、RabbitMQ），不仅知道‘怎么用’，更要追问‘为什么能’和‘底层如何实现’。可通过阅读优质源码（如Redis部分源码）和官方文档来深化理解。\", \"进行针对性模拟面试与表达训练：寻找伙伴或导师，针对‘解释某个技术概念’、‘设计某个系统’等类型题目进行练习。重点训练‘先定义核心概念，再分层展开论述’的结构化表达能力，确保回答切题且深入。\"]','你拥有不错的项目实践经验与表达流畅度，这是你的基石。但若想冲击更高阶的技术岗位，必须下功夫弥补原理深度的短板。从厘清每一个基础概念开始，让知识体系从‘知道用’走向‘懂得深’，你的潜力将得到真正释放。','[{\"tip\": \"微笑充分、声音沉稳、体态积极\", \"turn\": 1, \"emoji\": \"?\", \"score_avg\": 0, \"timestamp\": \"02:55\", \"elapsed_sec\": 175.8, \"tension_label\": \"? 极度自信\", \"tension_score\": 0, \"video_summary\": {\"frown_pct\": 0, \"smile_avg\": 0, \"blink_rate\": 0, \"high_stress\": false, \"poor_posture\": false, \"posture_slouch_pct\": 0, \"posture_forward_pct\": 0, \"posture_shrugging_pct\": 0}, \"speech_summary\": {\"speed_wpm\": 0, \"energy_level\": \"\", \"stability_pct\": -1}, \"difficulty_label\": \"热身\", \"difficulty_level\": 1}]',NULL,NULL,'2026-04-08 11:29:44',1,NULL,'[{\"question\": \"自我介绍与经验简述\", \"key_issue\": \"回答过于简略，未主动展示技术细节，错失建立第一印象的机会。\", \"performance\": \"一般\", \"accuracy_score\": 70, \"knowledge_level\": \"初级\"}, {\"question\": \"解释Python GIL机制的限制\", \"key_issue\": \"回答完全跑题，未触及GIL核心（全局解释器锁对多线程CPU密集型任务的限制）。\", \"performance\": \"薄弱\", \"accuracy_score\": 50, \"knowledge_level\": \"初级\"}, {\"question\": \"追问共享内存数据结构与进程间同步原子性\", \"key_issue\": \"未直接回答问题，转而复述项目经验，暴露对多进程编程底层机制不熟悉。\", \"performance\": \"薄弱\", \"accuracy_score\": 50, \"knowledge_level\": \"初级\"}]','{\"logic\": 70, \"fluency\": 75, \"accuracy\": 65, \"professionalism\": 60, \"stress_resistance\": 70}','\"Python 后端\"',68,'一对一','中文','关闭','{\"covered\":{\"语言核心\":[\"GIL机制\"],\"Web框架\":[\"FastAPI\"],\"数据库与缓存\":[\"SQLAlchemy\",\"Redis\",\"MySQL优化\"],\"性能与部署\":[\"Docker\"]},\"uncovered\":{\"语言核心\":[\"装饰器\",\"元类\",\"生成器/协程\",\"上下文管理器\",\"深浅拷贝\"],\"Web框架\":[\"Django ORM\",\"异步路由\"],\"异步编程\":[\"asyncio事件循环\",\"Task/Future\"],\"性能与部署\":[\"GC与内存管理\",\"Gunicorn/Uvicorn\",\"Celery\"],\"测试与质量\":[\"pytest\",\"Mock\",\"类型注解\"]},\"rate\":\"6/21\",\"percent\":\"29%\"}','{\"高并发场景\":{\"asked\":2,\"avg_score\":68.0},\"数据库与缓存\":{\"asked\":0,\"avg_score\":0},\"数据结构与算法\":{\"asked\":0,\"avg_score\":0},\"设计模式\":{\"asked\":0,\"avg_score\":0},\"语言核心\":{\"asked\":0,\"avg_score\":0},\"架构演进\":{\"asked\":0,\"avg_score\":0},\"代码设计\":{\"asked\":0,\"avg_score\":0},\"消息队列\":{\"asked\":0,\"avg_score\":0},\"DDD与工程架构\":{\"asked\":0,\"avg_score\":0},\"AI原生后端\":{\"asked\":0,\"avg_score\":0},\"Web框架\":{\"asked\":0,\"avg_score\":0},\"异步编程\":{\"asked\":0,\"avg_score\":0},\"系统设计\":{\"asked\":0,\"avg_score\":0},\"项目经历\":{\"asked\":0,\"avg_score\":0},\"团队协作\":{\"asked\":0,\"avg_score\":0},\"云原生与可观测性\":{\"asked\":0,\"avg_score\":0},\"性能与部署\":{\"asked\":0,\"avg_score\":0},\"故障排查\":{\"asked\":0,\"avg_score\":0},\"测试与工程化\":{\"asked\":0,\"avg_score\":0},\"全球化与多机房\":{\"asked\":0,\"avg_score\":0},\"成长与规划\":{\"asked\":0,\"avg_score\":0},\"语言底层演进\":{\"asked\":0,\"avg_score\":0},\"压力应对\":{\"asked\":0,\"avg_score\":0},\"网络与安全\":{\"asked\":0,\"avg_score\":0},\"AI架构场景\":{\"asked\":0,\"avg_score\":0}}','[{\"id\":\"q_python_高并发场景_40_004\",\"module\":\"高并发场景\",\"score\":68.0,\"difficulty\":\"mid\"},{\"id\":\"q_python_高并发场景_40_005\",\"module\":\"高并发场景\",\"score\":68.0,\"difficulty\":\"mid\"}]','{\"overall_level\":\"? 综合能力处于初中级水平（超过约 36% 的候选人），提升空间很大\",\"percentile\":36,\"module_positions\":[{\"module\":\"高并发场景\",\"score\":68.0,\"position\":\"? 低于中级标准，建议重点复习\"}],\"growth_tips\":[\"重点攻克【高并发场景】模块\"],\"dimension_comparison\":{\"accuracy\":{\"score\":65.0,\"level\":\"初级\",\"senior_standard\":90,\"gap_to_senior\":25.0},\"professionalism\":{\"score\":60.0,\"level\":\"初级\",\"senior_standard\":88,\"gap_to_senior\":28.0},\"logic\":{\"score\":70.0,\"level\":\"初级\",\"senior_standard\":88,\"gap_to_senior\":18.0},\"fluency\":{\"score\":75.0,\"level\":\"中级\",\"senior_standard\":82,\"gap_to_senior\":7.0},\"stress_resistance\":{\"score\":70.0,\"level\":\"中级\",\"senior_standard\":80,\"gap_to_senior\":10.0}}}','准确性不足，对GIL等核心概念的理解存在偏差，回答内容与问题关联度低。','知识深度有限，停留在技术应用层面，对底层原理和机制缺乏深入理解。',NULL),('e87df255-1f51-11f1-90cb-005056c00001','zhangsan','13800138000','iv_20240314_001','user_001','ai_001','{\"voice_id\": \"zh_male\", \"style_key\": \"1\", \"track_key\": \"2\"}','{\"logic\": 88, \"fluency\": 90, \"accuracy\": 85, \"professionalism\": 82, \"stress_resistance\": 85}','{\"speed\": 125, \"pauses\": 3, \"volume\": 72, \"clarity\": 88, \"fillers\": 2}','{\"emotion\": \"confident\", \"intensity\": 0.7, \"stability\": 0.8, \"positivity\": 0.85}',0.850,0.750,'可以在系统设计方面多准备些案例','B+','[\"表达流畅\", \"逻辑清晰\", \"技术基础扎实\"]','[\"项目经验不够深入\", \"对分布式系统理解不足\"]','[\"深入理解Spring源码\", \"学习微服务架构\", \"多做系统设计练习\"]','整体表现良好，技术基础扎实，建议在系统设计方面加强','{\"tip\": \"频繁眨眼、声音颤抖、坐立不安\", \"turn\": 1, \"emoji\": \"?\", \"score_avg\": 35.5, \"timestamp\": \"01:15\", \"elapsed_sec\": 75.2, \"tension_label\": \"? 高度紧张\", \"tension_score\": 78, \"video_summary\": {\"frown_pct\": 45, \"smile_avg\": 5, \"blink_rate\": 32, \"high_stress\": true, \"poor_posture\": true, \"posture_slouch_pct\": 60, \"posture_forward_pct\": 10, \"posture_shrugging_pct\": 25}, \"speech_summary\": {\"speed_wpm\": 180, \"energy_level\": \"高\", \"stability_pct\": 45}, \"difficulty_label\": \"困难\", \"difficulty_level\": 4}','2024-03-14 10:00:00','2024-03-14 10:30:00','2026-03-14 11:00:09',1,NULL,NULL,NULL,'java后端开发师',92,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),('e87dfdad-1f51-11f1-90cb-005056c00001','zhangsan','13912345678','iv_20240314_002','user_002','ai_002','{\"voice_id\": \"zh_female\", \"style_key\": \"2\", \"track_key\": \"1\"}','{\"logic\": 75, \"fluency\": 80, \"accuracy\": 70, \"professionalism\": 65, \"stress_resistance\": 75}','{\"speed\": 140, \"pauses\": 5, \"volume\": 80, \"clarity\": 75, \"fillers\": 4}','{\"emotion\": \"neutral\", \"intensity\": 0.6, \"stability\": 0.7, \"positivity\": 0.6}',0.650,0.600,'GIL机制理解不够深入，需要加强','B-','[\"沟通顺畅\", \"态度积极\", \"基础概念清楚\"]','[\"技术深度不足\", \"对底层原理理解不够\", \"缺乏项目经验\"]','[\"深入理解Python核心机制\", \"学习异步编程\", \"多做实战项目\"]','基础尚可，但深度不够，需要系统学习核心技术','{\"tip\": \"表情僵硬、语速忽快忽慢、眼神飘忽\", \"turn\": 2, \"emoji\": \"?\", \"score_avg\": 52, \"timestamp\": \"03:42\", \"elapsed_sec\": 222.3, \"tension_label\": \"? 中度紧张\", \"tension_score\": 55, \"video_summary\": {\"frown_pct\": 20, \"smile_avg\": 10, \"blink_rate\": 18, \"high_stress\": false, \"poor_posture\": true, \"posture_slouch_pct\": 35, \"posture_forward_pct\": 20, \"posture_shrugging_pct\": 15}, \"speech_summary\": {\"speed_wpm\": 150, \"energy_level\": \"中\", \"stability_pct\": 60}, \"difficulty_label\": \"标准\", \"difficulty_level\": 2}','2024-03-14 14:30:00','2024-03-14 15:00:00','2026-03-14 11:00:09',1,NULL,NULL,NULL,'python后端开发师',90,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),('e87e18b7-1f51-11f1-90cb-005056c00001','zhangsan','13755556666','iv_20240315_004','user_004','ai_004','{\"voice_id\": \"zh_female\", \"style_key\": \"2\", \"track_key\": \"4\"}','{\"logic\": 98, \"fluency\": 88, \"accuracy\": 95, \"professionalism\": 96, \"stress_resistance\": 90}','{\"speed\": 105, \"pauses\": 1, \"volume\": 70, \"clarity\": 98, \"fillers\": 0}','{\"emotion\": \"focused\", \"intensity\": 0.9, \"stability\": 0.95, \"positivity\": 0.9}',0.960,0.950,'数学基础扎实，算法能力强','A+','[\"数学功底深厚\", \"算法能力强\", \"思维严谨\", \"解题思路清晰\"]','[\"工程化经验较少\", \"沟通略显生硬\"]','[\"参与实际项目开发\", \"多和团队交流\", \"培养工程思维\"]','算法能力顶尖，建议补充工程实践经验','{\"tip\": \"全程微笑、回答流畅、坐姿端正\", \"turn\": 4, \"emoji\": \"?\", \"score_avg\": 92, \"timestamp\": \"07:50\", \"elapsed_sec\": 470.1, \"tension_label\": \"? 极度自信\", \"tension_score\": 5, \"video_summary\": {\"frown_pct\": 0, \"smile_avg\": 65, \"blink_rate\": 8, \"high_stress\": false, \"poor_posture\": false, \"posture_slouch_pct\": 0, \"posture_forward_pct\": 55, \"posture_shrugging_pct\": 0}, \"speech_summary\": {\"speed_wpm\": 115, \"energy_level\": \"低\", \"stability_pct\": 95}, \"difficulty_label\": \"简单\", \"difficulty_level\": 1}','2024-03-15 14:00:00','2024-03-15 14:40:00','2026-03-14 11:00:09',1,NULL,NULL,NULL,'java后端开发师',92,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),('e87e1ad1-1f51-11f1-90cb-005056c00001','zhangsan','15233334444','iv_20240316_005','user_005','ai_005','{\"voice_id\": \"zh_male\", \"style_key\": \"1\", \"track_key\": \"5\"}','{\"logic\": 70, \"fluency\": 92, \"accuracy\": 60, \"professionalism\": 75, \"stress_resistance\": 85}','{\"speed\": 150, \"pauses\": 4, \"volume\": 82, \"clarity\": 85, \"fillers\": 3}','{\"emotion\": \"passionate\", \"intensity\": 0.85, \"stability\": 0.75, \"positivity\": 0.9}',0.700,0.650,'沟通能力很强，但技术基础需要加强','C+','[\"沟通能力突出\", \"思维活跃\", \"学习意愿强\"]','[\"技术基础薄弱\", \"缺乏产品实战经验\"]','[\"系统学习技术基础\", \"参与产品项目实践\", \"多看竞品分析\"]','转行者，沟通能力强，需要补足技术基础','{\"tip\": \"抢答问题、语速过快、逻辑跳跃\", \"turn\": 7, \"emoji\": \"?\", \"score_avg\": 45, \"timestamp\": \"14:15\", \"elapsed_sec\": 855.4, \"tension_label\": \"? 焦虑不安\", \"tension_score\": 62, \"video_summary\": {\"frown_pct\": 30, \"smile_avg\": 8, \"blink_rate\": 22, \"high_stress\": true, \"poor_posture\": true, \"posture_slouch_pct\": 40, \"posture_forward_pct\": 25, \"posture_shrugging_pct\": 30}, \"speech_summary\": {\"speed_wpm\": 210, \"energy_level\": \"高\", \"stability_pct\": 50}, \"difficulty_label\": \"中等\", \"difficulty_level\": 3}','2024-03-16 11:00:00','2024-03-16 11:30:00','2026-03-14 11:00:09',1,NULL,NULL,NULL,'java后端开发师',65,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),('e87e25dc-1f51-11f1-90cb-005056c00001','lisi','15988889999','iv_20240310_006','user_006','ai_006','{\"voice_id\": \"zh_female\", \"style_key\": \"2\", \"track_key\": \"2\"}','{\"logic\": 50, \"fluency\": 55, \"accuracy\": 45, \"professionalism\": 40, \"stress_resistance\": 35}','{\"speed\": 90, \"pauses\": 15, \"volume\": 50, \"clarity\": 45, \"fillers\": 12}','{\"emotion\": \"anxious\", \"intensity\": 0.3, \"stability\": 0.4, \"positivity\": 0.3}',0.300,0.250,'基础薄弱，需要系统学习','D','[\"态度认真\"]','[\"基础薄弱\", \"表达不清晰\", \"缺乏自信\", \"准备不足\"]','[\"系统学习Java基础\", \"多做模拟面试\", \"加强项目练习\"]','第一次面试，表现不佳，需要系统提升','{\"tip\": \"主动反问、深入探讨、展现专业深度\", \"turn\": 10, \"emoji\": \"?\", \"score_avg\": 96.5, \"timestamp\": \"21:20\", \"elapsed_sec\": 1280.6, \"tension_label\": \"? 从容专注\", \"tension_score\": 3, \"video_summary\": {\"frown_pct\": 8, \"smile_avg\": 25, \"blink_rate\": 6, \"high_stress\": false, \"poor_posture\": false, \"posture_slouch_pct\": 0, \"posture_forward_pct\": 60, \"posture_shrugging_pct\": 0}, \"speech_summary\": {\"speed_wpm\": 110, \"energy_level\": \"低\", \"stability_pct\": 98}, \"difficulty_label\": \"高级\", \"difficulty_level\": 4}','2024-03-10 09:00:00','2024-03-10 09:20:00','2026-03-14 11:00:09',1,NULL,NULL,NULL,'java后端开发师',45,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),('e87e27ee-1f51-11f1-90cb-005056c00001','lisi','15988889999','iv_20240317_007','user_006','ai_007','{\"voice_id\": \"zh_female\", \"style_key\": \"2\", \"track_key\": \"2\"}','{\"logic\": 68, \"fluency\": 70, \"accuracy\": 65, \"professionalism\": 60, \"stress_resistance\": 60}','{\"speed\": 110, \"pauses\": 8, \"volume\": 65, \"clarity\": 70, \"fillers\": 5}','{\"emotion\": \"neutral\", \"intensity\": 0.6, \"stability\": 0.6, \"positivity\": 0.6}',0.600,0.550,'有明显进步，继续努力','C','[\"态度积极\", \"有明显进步\", \"基础概念清晰\"]','[\"深度不够\", \"项目经验少\"]','[\"深入学习框架原理\", \"参与实际项目\", \"加强练习\"]','第二次面试，进步明显，建议继续努力','{\"tip\": \"低头看稿、声音微弱、回避眼神\", \"turn\": 11, \"emoji\": \"?\", \"score_avg\": 38, \"timestamp\": \"23:45\", \"elapsed_sec\": 1425.9, \"tension_label\": \"? 缺乏自信\", \"tension_score\": 70, \"video_summary\": {\"frown_pct\": 25, \"smile_avg\": 2, \"blink_rate\": 20, \"high_stress\": true, \"poor_posture\": true, \"posture_slouch_pct\": 65, \"posture_forward_pct\": 5, \"posture_shrugging_pct\": 35}, \"speech_summary\": {\"speed_wpm\": 100, \"energy_level\": \"低\", \"stability_pct\": 55}, \"difficulty_label\": \"标准\", \"difficulty_level\": 2}','2024-03-17 10:30:00','2024-03-17 11:00:00','2026-03-14 11:00:09',1,NULL,NULL,NULL,'java后端开发师',60,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
/*!40000 ALTER TABLE `interview_record` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `like_record`
--

DROP TABLE IF EXISTS `like_record`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `like_record` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` varchar(50) NOT NULL,
  `target_id` int(11) NOT NULL COMMENT '帖子/评论ID',
  `target_type` tinyint(4) NOT NULL COMMENT '1帖子 2评论',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_target` (`user_id`,`target_id`,`target_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='点赞记录表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `like_record`
--

LOCK TABLES `like_record` WRITE;
/*!40000 ALTER TABLE `like_record` DISABLE KEYS */;
/*!40000 ALTER TABLE `like_record` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `position`
--

DROP TABLE IF EXISTS `position`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `position` (
  `id` varchar(50) NOT NULL COMMENT '职位ID',
  `position_name` varchar(100) NOT NULL COMMENT '职位名称',
  `company_name` varchar(100) NOT NULL COMMENT '公司名称',
  `city` varchar(50) NOT NULL COMMENT '城市',
  `salary` varchar(50) DEFAULT NULL COMMENT '薪资范围',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `position`
--

LOCK TABLES `position` WRITE;
/*!40000 ALTER TABLE `position` DISABLE KEYS */;
INSERT INTO `position` VALUES ('0905610a-1568-11f1-9213-23e2077a4f1e','Java开发工程师','字节跳动','北京','20-30K'),('090566ce-1568-11f1-9213-23e2077a4f1e','前端开发工程师','阿里巴巴','上海','15-25K'),('090567a1-1568-11f1-9213-23e2077a4f1e','Python开发','腾讯','深圳','25-35K'),('090567e1-1568-11f1-9213-23e2077a4f1e','测试工程师','美团','北京','15-20K'),('09056814-1568-11f1-9213-23e2077a4f1e','产品经理','百度','北京','20-40K'),('e4b222e3-1611-11f1-9213-23e2077a4f1e','外包Java开发工程师','华为','东莞','10K');
/*!40000 ALTER TABLE `position` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `post`
--

DROP TABLE IF EXISTS `post`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `post` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` varchar(50) NOT NULL COMMENT '发布者ID',
  `title` varchar(200) NOT NULL COMMENT '标题',
  `content` text COMMENT '内容',
  `images` text COMMENT '图片URL列表,逗号分隔',
  `view_count` int(11) DEFAULT '0' COMMENT '浏览数',
  `like_count` int(11) DEFAULT '0' COMMENT '点赞数',
  `comment_count` int(11) DEFAULT '0' COMMENT '评论数',
  `status` tinyint(4) DEFAULT '1' COMMENT '状态 1正常 0删除',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_create_time` (`create_time`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COMMENT='帖子表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `post`
--

LOCK TABLES `post` WRITE;
/*!40000 ALTER TABLE `post` DISABLE KEYS */;
INSERT INTO `post` VALUES (1,'1','测试','我要和这个项目爆了',NULL,0,0,0,0,'2026-03-16 23:37:36','2026-03-16 23:37:36'),(2,'1','测试','我要和这个项目报了*10086',NULL,0,0,0,1,'2026-03-16 23:42:13','2026-03-21 11:23:32'),(3,'2','测试','我要和这个项目爆了',NULL,0,0,1,1,'2026-03-21 11:13:49','2026-03-21 11:13:49'),(4,'1','测试','我要和这个项目爆了',NULL,0,0,0,1,'2026-03-21 11:14:00','2026-03-21 11:14:00'),(5,'2','测试','我要和这个项目爆了',NULL,0,0,0,1,'2026-03-21 11:23:54','2026-03-21 11:23:54'),(6,'user_001','双非本科拿到大厂实习，我做对了这3件事','从大二开始，我做了三件事：1. 刷LeetCode，每天1-2题，坚持了整整一年；2. 参加开源项目，在GitHub上贡献代码；3. 主动找学长内推。简历投了50多家，面了10家，最后拿到字节的实习offer。经验就是：别怕被拒，投就完事了！',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40'),(7,'user_002','实习一个月，我明白了代码规范和文档的重要性','刚进公司，写的代码被leader打回来3次。后来才发现，学校里写的代码能跑就行，但工作中，可读性比炫技重要一万倍。现在每次提交前都会自查：变量命名有意义吗？有注释吗？能让人看懂吗？',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40'),(8,'user_003','面试官问“你有什么想问我的”，到底该问什么？','别问“加班多吗”“工资能涨吗”，太low了。可以问：团队目前最大的技术挑战是什么？这个岗位未来的发展方向？您对这个岗位新人的期望是什么？这些会让面试官觉得你有思考有规划。',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40'),(9,'user_004','大厂HR：这样写简历，3秒就能抓住我','HR看简历平均8秒。1. 项目经验用STAR法则（情境、任务、行动、结果），能量化的尽量量化；2. 技术栈要具体，别写“熟悉Java”，写“熟悉Java并发编程、JVM调优”；3. 排版干净，PDF格式，文件名用“姓名_学校_岗位”。',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40'),(10,'user_005','简历上的项目经历怎么写才不“水”？','别写“做了一个电商系统”，太假了。可以写：基于SpringBoot+MyBatis开发，实现了订单模块，通过Redis缓存提升查询效率30%；参与了数据库设计，优化慢查询5条。细节决定一切！',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40'),(11,'user_006','秋招0 offer到春招3个offer，我做了什么改变','秋招时只刷题，笔试能过面试挂。后来发现：1. 八股文要背但更要理解原理；2. 项目要能讲清楚难点和解决方案；3. 每次面试后复盘录音，把不会的问题记下来。春招终于拿到了心仪的offer！',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40'),(12,'user_007','秋招复盘：这些坑你们千万别踩','1. 简历投太晚，9月份才开始投，错过很多提前批；2. 只投大厂，中小厂完全没看，结果大厂全挂了心态崩了；3. 没准备场景题，被问“秒杀系统怎么设计”直接懵。建议：提前准备，广撒网！',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40'),(13,'user_008','银行/国企技术岗面经分享','银行技术岗面试和互联网不太一样：1. 看重基础，Java基础、数据库、网络问得很细；2. 会问项目，但更关注你做事的思路和稳定性；3. 群面环节，表达清晰、有团队意识很重要。待遇不错，955真的香！',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40'),(14,'user_009','自学Java后端路线图（大二到大四）','大二：Java基础→MySQL→Servlet/JSP；大三：SpringBoot→MyBatis→Redis→MQ；大三暑假：做项目（如秒杀系统），刷LeetCode；大四：背八股文，投简历。跟着这个节奏走，稳！',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40'),(15,'user_010','除了Java，后端还需要学什么？','1. Linux常用命令（必会）；2. Docker（部署神器）；3. Git（版本控制）；4. 设计模式（代码优雅必备）；5. 数据结构与算法（面试必考）。这些学好了，面试真的加分！',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40'),(16,'user_011','普通二本的我，是如何面对学历焦虑的','学历不够，技术来凑。我花了两年时间，把Java体系啃透了，LeetCode刷了400+，GitHub上有个500+star的项目。面试时没人问我学历，都在问我项目和技术。别让学历成为你的心魔，技术才是硬道理。',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40'),(17,'user_012','大三开始准备秋招，时间线怎么安排？','3-4月：完善简历，复习基础；5-6月：刷题，准备八股文；7-8月：投递提前批，参加笔试面试；9-10月：秋招高峰期，多面试多复盘；11-12月：收offer，选公司。别拖到最后，早点准备！',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40'),(18,'user_001','那些说“学历不重要”的人，后来怎么样了？','学历确实不是唯一标准，但它是敲门砖。如果你学历一般，就努力让项目经验、竞赛奖项、实习经历成为你的亮点。我身边学历普通但技术强的同学，最后都有好去处。关键是：你得有东西拿得出手。',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40'),(19,'user_003','技术岗面试，这5个问题90%会问','1. 自我介绍（1-2分钟，别太长）；2. 讲一个你最满意的项目（难点+解决方案）；3. Java内存模型/垃圾回收；4. 数据库索引/优化；5. 你还有什么想问的？提前准备，面试不慌。',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40'),(20,'user_007','拿到offer后，怎么选择公司？','1. 看业务方向，是否感兴趣；2. 看技术栈，是否有成长空间；3. 看团队氛围，可以问问实习过的学长；4. 看薪资福利，但不作为唯一标准。第一份工作，成长比钱重要。',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40'),(21,'user_011','给大一新生的建议：怎么规划大学四年','大一：学好专业课，打基础；大二：学一门语言（Java/Python），做小项目；大三：深入学习框架，找实习；大四：秋招/考研/出国。别浪费时间，四年很快！',NULL,0,0,0,1,'2026-03-21 14:16:40','2026-03-21 14:16:40');
/*!40000 ALTER TABLE `post` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `user` (
  `id` varchar(255) NOT NULL,
  `user_name` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES ('1','zhangsan','123456','zhangsan@test.com'),('3','wangwu','123','wangwu@test.com'),('4','lisi','123456','lisi@test.com'),('6','wangba','123456','wangba@qq.com');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `weakness`
--

DROP TABLE IF EXISTS `weakness`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `weakness` (
  `id` varchar(50) NOT NULL COMMENT '记录ID',
  `user_name` varchar(100) DEFAULT NULL COMMENT '用户姓名',
  `interview_id` varchar(50) DEFAULT NULL COMMENT '面试ID',
  `eval_data` json DEFAULT NULL COMMENT '雷达图结果',
  `speech_summary` json DEFAULT NULL COMMENT '语音分析',
  `fusion_data` json DEFAULT NULL COMMENT '情绪画像',
  `hire_probability` decimal(4,3) DEFAULT NULL COMMENT '录取概率',
  `overall_rating` varchar(10) DEFAULT NULL COMMENT '整体评级',
  `strengths` json DEFAULT NULL COMMENT '优势列表',
  `weaknesses` json DEFAULT NULL COMMENT '劣势列表',
  `improvement_plan` json DEFAULT NULL COMMENT '改进建议',
  `summary` text COMMENT '总结',
  `emotion_time_line` json DEFAULT NULL COMMENT '情绪时间线',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `pass_probability` varchar(55) DEFAULT NULL,
  `question_analysis` json DEFAULT NULL,
  `radar_scores` json DEFAULT NULL,
  `position` varchar(55) DEFAULT NULL,
  `overall_score` decimal(10,0) DEFAULT NULL,
  `track_coverage` text COMMENT '知识点覆盖情况',
  `coverage_radar` text COMMENT '各模块雷达图分数',
  `benchmark_analysis` text COMMENT '能力对标分析',
  `technical_accuracy` varchar(255) DEFAULT NULL COMMENT '技术准确性评价',
  `knowledge_depth` varchar(255) DEFAULT NULL COMMENT '知识深度评价',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='面试记录表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `weakness`
--

LOCK TABLES `weakness` WRITE;
/*!40000 ALTER TABLE `weakness` DISABLE KEYS */;
INSERT INTO `weakness` VALUES ('e4f1dd4a-a440-4d91-ad35-1e0c74dc2381','zhangsan','iv_20260411_154040_zhangsan','{\"logic\": 7.5, \"fluency\": 15, \"accuracy\": 5, \"professionalism\": 2.5, \"stress_resistance\": 40}',NULL,NULL,0.050,'D','[\"在压力下有一定恢复能力（第二轮抗压分数显著提升）\", \"语言表达具备基本的流畅性\"]','[\"技术知识严重匮乏，核心概念理解错误\", \"面试态度消极，存在放弃倾向\", \"逻辑思维与专业表述能力薄弱\"]','[\"夯实基础：立即系统学习Java核心语法与面向对象思想。推荐《Java核心技术 卷I》前8章，并完成每章练习题，建立正确知识框架。\", \"专项突破：针对面试常考的新特性（如密封类、记录类、模式匹配），通过Oracle官方教程、B站优质视频（如‘黑马程序员Java17新特性’）学习，并手写代码示例，理解其设计目的与编译期约束。\", \"模拟练习与心态调整：每日进行自述式知识复盘（如‘向我解释密封类’），并参与低压力模拟面试（如与同学互面），重点练习在‘不知道’时如何策略性回应（如请求提示、关联已知知识），而非直接放弃。\"]','本次面试暴露了技术基础与面试态度的双重危机。技术之路道阻且长，起点低不可怕，可怕的是自我放弃。请正视差距，从最基础的‘Hello World’和面向对象重新出发，用持续的代码练习重建信心与能力。','[{\"tip\": \"微笑充分、声音沉稳、体态积极\", \"turn\": 1, \"emoji\": \"?\", \"score_avg\": 0, \"timestamp\": \"01:11\", \"elapsed_sec\": 71.6, \"tension_label\": \"? 极度自信\", \"tension_score\": 0, \"video_summary\": {\"frown_pct\": 0, \"smile_avg\": 0, \"blink_rate\": 0, \"high_stress\": false, \"poor_posture\": false, \"posture_slouch_pct\": 0, \"posture_forward_pct\": 0, \"posture_shrugging_pct\": 0}, \"speech_summary\": {\"speed_wpm\": 0, \"energy_level\": \"\", \"stability_pct\": -1}, \"difficulty_label\": \"热身\", \"difficulty_level\": 1}, {\"tip\": \"微笑充分、声音沉稳、体态积极\", \"turn\": 2, \"emoji\": \"?\", \"score_avg\": 4, \"timestamp\": \"02:15\", \"elapsed_sec\": 135.3, \"tension_label\": \"? 极度自信\", \"tension_score\": 0, \"video_summary\": {\"frown_pct\": 0, \"smile_avg\": 0, \"blink_rate\": 0, \"high_stress\": false, \"poor_posture\": false, \"posture_slouch_pct\": 0, \"posture_forward_pct\": 0, \"posture_shrugging_pct\": 0}, \"speech_summary\": {\"speed_wpm\": 0, \"energy_level\": \"\", \"stability_pct\": -1}, \"difficulty_label\": \"热身\", \"difficulty_level\": 1}]','2026-04-11 15:40:41',NULL,'[{\"question\": \"Java 17密封类的应用场景与示例\", \"key_issue\": \"回答“我什么都不会”，态度消极，完全放弃作答。\", \"performance\": \"薄弱\", \"accuracy_score\": 0, \"knowledge_level\": \"初级\"}, {\"question\": \"再次解释密封类，并举例结合记录类\", \"key_issue\": \"回答完全偏离技术主题，混淆概念，未体现任何有效理解。\", \"performance\": \"薄弱\", \"accuracy_score\": 10, \"knowledge_level\": \"初级\"}]','{\"logic\": 7.5, \"fluency\": 15, \"accuracy\": 5, \"professionalism\": 2.5, \"stress_resistance\": 40}','Java 后端',14,'{\"covered\":{},\"uncovered\":{\"JVM原理\":[\"内存模型\",\"GC算法\",\"类加载/双亲委派\",\"JIT编译\",\"内存泄漏排查\"],\"并发编程\":[\"ConcurrentHashMap\",\"AQS\",\"ThreadPoolExecutor\",\"volatile\",\"synchronized锁升级\"],\"Spring生态\":[\"IoC/Bean生命周期\",\"AOP动态代理\",\"Spring Boot自动装配\",\"Spring事务\"],\"微服务与分布式\":[\"Spring Cloud\",\"分布式事务\",\"CAP/BASE\"],\"数据库\":[\"MySQL索引\",\"MVCC\",\"慢SQL优化\",\"MyBatis缓存\",\"分库分表\"],\"消息队列\":[\"Kafka\",\"RabbitMQ\",\"消息可靠性\"],\"设计模式\":[\"常用设计模式\"]},\"rate\":\"0/26\",\"percent\":\"0%\"}',NULL,'{\"overall_level\":\"? 综合能力处于初中级水平（超过约 10% 的候选人），提升空间很大\",\"percentile\":10,\"module_positions\":[],\"growth_tips\":[],\"dimension_comparison\":{\"accuracy\":{\"score\":5.0,\"level\":\"初级\",\"senior_standard\":90,\"gap_to_senior\":85.0},\"professionalism\":{\"score\":2.5,\"level\":\"初级\",\"senior_standard\":88,\"gap_to_senior\":85.5},\"logic\":{\"score\":7.5,\"level\":\"初级\",\"senior_standard\":88,\"gap_to_senior\":80.5},\"fluency\":{\"score\":15.0,\"level\":\"初级\",\"senior_standard\":82,\"gap_to_senior\":67.0},\"stress_resistance\":{\"score\":40.0,\"level\":\"初级\",\"senior_standard\":80,\"gap_to_senior\":40.0}}}','\"技术回答完全错误，将‘密封类’误解为物理‘密闭空间’，未展示任何有效技术知识。\"','\"对Java新特性（如密封类、记录类）缺乏基本认知，知识深度处于入门以下水平。\"');
/*!40000 ALTER TABLE `weakness` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-04-11 16:06:52
