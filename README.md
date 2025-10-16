## 运行环境
| 软件  |  版本  |
| :---: | :----: |
| Redis | 7.2.8  |
| MySQL | 8.0.42 |
| JAVA  |   8.0    |
| Nacos | 2.2.3  |
| Node.js | @latest |

> MySQL 需要使用的数据库名为`clouddemo`，用户名指定为`root`, 密码指定为`123456`

## 运行项目

### 打包代码
```bash
#!/bin/bash

# 进入demo目录

# 打包gateway服务
mvn clean package -pl gateway -am "-Dmaven.test.skip=true"

# 打包service-user
mvn clean package -pl services/service-user -am "-Dmaven.test.skip=true"

# 打包service-product
mvn clean package -pl services/service-product -am "-Dmaven.test.skip=true"

# 打包service-order
mvn clean package -pl services/service-order -am "-Dmaven.test.skip=true"
```

### 运行Jar包
```bash
#!/bin/bash

# gateway
java -jar gateway/target/gateway-1.0-SNAPSHOT.jar --server.port=9027 # 默认端口，可选

# user
java -jar services/service-user/target/service-user-1.0-SNAPSHOT.jar --server.port=9026 # 默认端口,可选

# product
java -jar services/service-product/target/service-product-1.0-SNAPSHOT.jar --server.port=9020 # 默认端口,可选

# order
java -jar services/service-order/target/service-order-1.0-SNAPSHOT.jar --server.port=9024 # 默认端口,可选
```

### 运行web项目
```bash
# 进入web目录

# 安装依赖
npm install

# 运行源码
npm run dev
```

## 微服务架构
```plantuml
package "分布式" {

package "注册中心/配置中心nacos" {

component  注册中心
component  配置中心
}


package "服务器192.168.0.1" {

component  用户1
component  订单1
}

package "服务器192.168.0.2" {

component  商品1
component  订单2
}

[商品1] --left->  [注册中心] :服务注册
[订单1] --up->  [注册中心] :服务注册
[订单1] ---up->  [注册中心] :服务发现,订单在哪里?
[用户1] ---up->  [配置中心] :读取配置
}
```

```plantuml
package "分布式" {

package "服务器192.168.0.1" {

component  用户1
component  订单1
}

package "服务器192.168.0.2" {

component  商品1
component  订单2
}

[订单1] -right->[商品1]: 远程调用: Spring Cloud OpenFeign
}
```

```plantuml
package "分布式" {

package "前端"  {

component  web
}

package "Gateway"  {
component  "网关" as gateway
}

package "服务器192.168.0.1" {

component  用户1
component  订单1
}

package "服务器192.168.0.2" {

component  商品1
component  订单2
}

package "服务器192.168.0.3" {

component  商品2
component  用户2
}

[gateway] -down->  [服务器192.168.0.1]
[gateway] -down->  [服务器192.168.0.2]
[gateway] -down->  [服务器192.168.0.3]
[web] -right->  [gateway]
}
```


```plantuml
actor "前端用户" as User
participant "User模块" as UserService
participant "数据库" as DB
participant "Product模块" as ProductService
participant "Order模块" as OrderService

' 注册流程
User -> UserService : 注册请求(用户名、密码)
UserService -> DB : 保存用户信息
DB --> UserService : 保存成功
UserService --> User : 注册成功

' 登录流程
User -> UserService : 登录请求(用户名、密码)
UserService -> DB : 验证用户信息
DB --> UserService : 验证通过
UserService --> User : 返回JWT令牌

' 商品查询流程
User -> ProductService : 获取商品列表(JWT)
ProductService -> OrderService : 查询用户历史订单(UserID)
alt 有订单记录
    OrderService --> ProductService : 返回订单ID列表
    ProductService -> OrderService : 获取订单商品ID(订单ID)
    OrderService --> ProductService : 返回商品ID列表
    ProductService -> DB : 查询商品详情(商品ID)
    DB --> ProductService : 返回商品信息
    ProductService -> DB : 获取同类商品(商品种类)
    DB --> ProductService : 返回同类商品
    ProductService --> User : 优先展示同类商品\n+普通商品列表
else 无订单记录
    OrderService --> ProductService : 无订单
    ProductService -> DB : 获取全部商品
    DB --> ProductService : 返回商品列表
    ProductService --> User : 返回普通商品列表
end
```