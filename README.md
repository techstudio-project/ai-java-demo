# cola5-mall-backend

基于 **COLA 5 分层思想**（adapter/app/domain/infrastructure）实现的电商后台单体服务。

## 技术栈
- Spring Boot 2.7.x
- Java 8
- MyBatis-Plus
- Spring Security + JWT
- MySQL

## 核心能力
1. **COLA5 分层架构**：
   - `adapter`：接口适配层（REST Controller、全局异常处理、统一返回）
   - `app`：应用服务层（用例编排）
   - `domain`：领域层（领域模型、领域服务、网关接口）
   - `infrastructure`：基础设施层（网关实现、MyBatis-Plus、JWT、安全配置）
2. **JWT 认证体系**：注册、登录、颁发 token、全局认证拦截。
3. **统一治理能力**：统一响应体、全局异常拦截、自定义异常、错误码。
4. **订单全流程**：创建 -> 支付 -> 发货 -> 完成 / 取消。

## 快速启动
```bash
# 1) 创建数据库并执行建表
mysql -uroot -proot -e "create database if not exists cola_mall default charset utf8mb4;"
mysql -uroot -proot cola_mall < src/main/resources/schema.sql

# 2) 启动应用
mvn spring-boot:run
```

## API 示例
### 1. 注册
`POST /api/auth/register`
```json
{
  "username": "tom",
  "password": "123456",
  "nickname": "Tom"
}
```

### 2. 登录
`POST /api/auth/login`
```json
{
  "username": "tom",
  "password": "123456"
}
```
返回 token 后，在请求头传：
`Authorization: Bearer <token>`

### 3. 订单流程
- `POST /api/orders` 创建订单
- `POST /api/orders/{id}/pay` 支付
- `POST /api/orders/{id}/ship` 发货
- `POST /api/orders/{id}/complete` 完成
- `POST /api/orders/{id}/cancel` 取消
- `GET /api/orders` 查询我的订单
