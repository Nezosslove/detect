# supervision-backstage（诚信监理系统后台业务服务）

基于诚信公司的机二高监理项目业务场景研发本监理管理系统

## 1. 包结构（根路径：com.gdctjt.backstage）

| 包名包名                            | 注释                                                     |
| :---------------------------------- | -------------------------------------------------------- |
| com.gdctjt.backstage.core     | 核心包（工具类、枚举常量、中间件代码、基础核心封装代码） |
| com.gdctjt.backstage.redis    | 初始化redis业务数据                                      |
| com.gdctjt.backstage.sys      | 系统管理中心业务代码（（api接口规则：/sys/模块/xxx））   |
| com.gdctjt.backstage.模块包名 | 项目中心业务代码模块（api接口规则：/简称/模块/xxx）      |

## 2. 项目中心代码模块说明

| 模块         |                            英文注释 | 简称（数据表前缀） | 接口           | 包名                            |
| :----------- | ----------------------------------: | :----------------: | -------------- | ------------------------------- |
| 基础设置     |                       basic setting |         basic         | /basic/类名/xxx   | basicsetting                    |
| 综合管理     |             *integrated management* |         integrated         | /integrated/类名/xxx   | *integrated*          |
| 工程管理     |            *engineering management* |         engineering         | /engineering/类名/xxx   | engineering           |
| 合约管理     |               *contract management* |         contract         | /contract/类名/xxx   | *contract*            |
| 外部安全管理 |          External safety management |        external        | /external/类名/xxx | externalsafety        |
| 内部安全管理 |          Internal safety management |        internal        | /internal/类名/xxx | internalsafety        |
| 环保管理     | *environment protecting management* |        environment        | /environment/类名/xxx | environmentprotecting |

