# 一、SpringBoot2核心技术-基础入门

## 学习要求

- 熟悉Spring基础
- 熟悉Maven使用

## 环境要求

- Java8及以上
- Maven 3.3及以上：https://docs.spring.io/spring-boot/docs/current/reference/html/getting-started.html#getting-started-system-requirements

## 学习资料

- 文档地址： https://www.yuque.com/atguigu/springboot
  - 文档不支持旧版本IE、Edge浏览器，请使用chrome或者firefox

- 视频地址： http://www.gulixueyuan.com/    https://www.bilibili.com/video/BV19K4y1L7MT?p=1
- 源码地址：https://gitee.com/leifengyang/springboot2

## 01、Spring与SpringBoot

### 1、Spring能做什么

#### 1.1、Spring的能力

![img](assets/1602641710418-5123a24a-60df-4e26-8c23-1d93b8d998d9.png)



#### 1.2、Spring的生态

https://spring.io/projects/spring-boot



覆盖了：

web开发

数据访问

安全控制

分布式

消息服务

移动开发

批处理

......

#### 1.3、Spring5重大升级

##### 1.3.1、响应式编程

![img](assets/1602642309979-eac6fe50-dc84-49cc-8ab9-e45b13b90121.png)

##### 1.3.2、内部源码设计

基于Java8的一些新特性，如：接口默认实现。重新设计源码架构。

### 2、为什么用SpringBoot

> Spring Boot makes it easy to create stand-alone, production-grade Spring based Applications that you can "just run".
>
> 能快速创建出生产级别的Spring应用
>

#### 2.1、SpringBoot优点

- Create stand-alone Spring applications
  - 创建独立Spring应用

- Embed Tomcat, Jetty or Undertow directly (no need to deploy WAR files)
  - 内嵌web服务器

- Provide opinionated 'starter' dependencies to simplify your build configuration
  - ·自动starter依赖，简化构建配置

- Automatically configure Spring and 3rd party libraries whenever possible
  - 自动配置Spring以及第三方功能

- Provide production-ready features such as metrics, health checks, and externalized configuration
  - 提供生产级别的监控、健康检查及外部化配置

- Absolutely no code generation and no requirement for XML configuration
  - 无代码生成、无需编写XML


> SpringBoot是整合Spring技术栈的一站式框架
>
> SpringBoot是简化Spring技术栈的快速开发脚手架
>

#### 2.2、SpringBoot缺点

- 人称版本帝，迭代快，需要时刻关注变化
- 封装太深，内部原理复杂，不容易精通

### 3、时代背景

#### 3.1、微服务

[James Lewis and Martin Fowler (2014)](https://martinfowler.com/articles/microservices.html)  提出微服务完整概念。https://martinfowler.com/microservices/

In short, the **microservice architectural style** is an approach to developing a single application as a **suite of small services**, each **running in its own process** and communicating with **lightweight** mechanisms, often an **HTTP** resource API. These services are **built around business capabilities** and **independently deployable** by fully **automated deployment** machinery. There is a **bare minimum of centralized management** of these services, which may be **written in different programming languages** and use different data storage technologies.-- [James Lewis and Martin Fowler (2014)](https://martinfowler.com/articles/microservices.html)

- 微服务是一种架构风格
- 一个应用拆分为一组小型服务
- 每个服务运行在自己的进程内，也就是可独立部署和升级
- 服务之间使用轻量级HTTP交互
- 服务围绕业务功能拆分
- 可以由全自动部署机制独立部署
- 去中心化，服务自治。服务可以使用不同的语言、不同的存储技术

#### 3.2、分布式

![img](assets/1599562347965-a617a866-4270-44e9-9c5b-ced552683eda.png)

##### 分布式的困难

- 远程调用
- 服务发现
- 负载均衡
- 服务容错
- 配置管理
- 服务监控
- 链路追踪
- 日志管理
- 任务调度
- ......

##### 分布式的解决

- SpringBoot + SpringCloud

![img](assets/1599799119457-841ef47a-6585-4ca4-8e3d-8298e796012c.png)

#### 3.3、云原生

原生应用如何上云。 Cloud Native

##### 上云的困难

- 服务自愈
- 弹性伸缩
- 服务隔离
- 自动化部署
- 灰度发布
- 流量治理
- ......

##### 上云的解决

![img](assets/1599563498261-8b0b4d86-bd9b-49a3-aefc-89696a375dcb.png)

### 4、如何学习SpringBoot

#### 4.1、官网文档架构

![img](assets/1602654700738-b6c50c90-0649-4d62-98d3-57658caf0fdb.png)



![img](assets/1602654837853-48916a4f-cb5a-422c-ba7a-83b027c5bf24.png)



查看版本新特性；

https://github.com/spring-projects/spring-boot/wiki#release-notes

![img](assets/1602730009896-1b651f2c-133c-4f62-b21c-92a002f09e73.png)

## 02、SpringBoot2入门

### 1、系统要求

- [Java 8](https://www.java.com/) & 兼容java14 .
- Maven 3.3+
- idea 2024.1.4

#### 1.1、maven设置

```xml
<mirror>  
    <id>aliyunmaven</id> 
    <!-- 中心仓库的 mirror(镜像) -->		
    <name>阿里云公共仓库</name>  
    <url>https://maven.aliyun.com/repository/public</url>
    <mirrorOf>*</mirrorOf>          
</mirror>
 
<profiles>
     <profile>
          <id>jdk-1.8</id>
          <activation>
            <activeByDefault>true</activeByDefault>
            <jdk>1.8</jdk>
          </activation>
          <properties>
            <maven.compiler.source>1.8</maven.compiler.source>
            <maven.compiler.target>1.8</maven.compiler.target>
            <maven.compiler.compilerVersion>1.8</maven.compiler.compilerVersion>
          </properties>
     </profile>
</profiles>
```

### 2、HelloWorld

需求：浏览发送/hello请求，响应 Hello，Spring Boot 2 

#### 2.1、创建maven工程

#### 2.2、引入依赖

```xml
<!--SpringBoot使用最新版本为2.7-->
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>2.7.18</version>
</parent>

<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
</dependencies>
```

#### 2.3、创建主程序

```java
/**
 * 主程序类
 * @SpringBootApplication：这是一个SpringBoot应用
 */
@SpringBootApplication
public class MainApplication {

    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class,args);
    }
}
```

#### 2.4、编写业务

```java
@RestController
public class HelloController {

    @RequestMapping("/hello")
    public String handle01(){
        return "Hello, Spring Boot 2!";
    }
}
```

#### 2.5、测试

直接运行main方法

#### 2.6、简化配置

application.properties

```properties
server.port=8888
```

#### 2.7、简化部署

![image-20250929014923090](assets/image-20250929014923090.png)

```xml
<build>
    <plugins>
        <plugin>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-maven-plugin</artifactId>
        </plugin>
    </plugins>
</build>
```

![image-20250929015137849](assets/image-20250929015137849.png)

把项目打成jar包，直接在目标服务器执行即可。

注意点：

- 取消掉cmd的快速编辑模式

## 03、了解自动配置原理

### 1、SpringBoot特点

#### 1.1、依赖管理

- 父项目做依赖管理

```xml
依赖管理    
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>2.7.18</version>
</parent>

他的父项目
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-dependencies</artifactId>
   	<version>2.7.18</version>
</parent>

几乎声明了所有开发中常用的依赖的版本号,自动版本仲裁机制
```

- 开发导入starter场景启动器

```xml
1、见到很多 spring-boot-starter-* ： *就某种场景
2、只要引入starter，这个场景的所有常规需要的依赖我们都自动引入
3、SpringBoot所有支持的场景
https://docs.spring.io/spring-boot/docs/current/reference/html/using-spring-boot.html#using-boot-starter
4、见到的  *-spring-boot-starter： 第三方为我们提供的简化开发的场景启动器。
5、所有场景启动器最底层的依赖
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter</artifactId>
  <version>2.7.18</version>
  <scope>compile</scope>
</dependency>
```

- 无需关注版本号，自动版本仲裁

```xml
1、引入依赖默认都可以不写版本
2、引入非版本仲裁的jar，要写版本号。
```

- 可以修改默认版本号

```xml
1、查看spring-boot-dependencies里面规定当前依赖的版本 用的 key为 8.0.21。
2、在当前项目里面重写配置
    <properties>
        <mysql.version>5.1.43</mysql.version>
    </properties>
```

#### 1.2、自动配置

- 自动配好Tomcat
  - 引入Tomcat依赖。
  - 配置Tomcat


```xml
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-tomcat</artifactId>
  <version>2.7.18</version>
  <scope>compile</scope>
</dependency>
```

- 自动配好SpringMVC
- - 引入SpringMVC全套组件
  - 自动配好SpringMVC常用组件（功能）
- 自动配好Web常见功能，如：字符编码问题
  - SpringBoot帮我们配置好了所有web开发的常见场景

- 默认的包结构
  - 主程序所在包及其下面的**所有子包**里面的组件都会被默认扫描进来
  - 无需以前的包扫描配置
  - 想要改变扫描路径，@SpringBootApplication(scanBasePackages=**"com.lsx"**)
    - 或者@ComponentScan 指定扫描路径


```java
@SpringBootApplication(scanBasePackages="com.lsx")
等同于
@SpringBootConfiguration
@EnableAutoConfiguration
@ComponentScan("com.lsx")
```

- 各种配置拥有默认值
  - 默认配置最终都是映射到某个类上，如：MultipartProperties
  - 配置文件的值最终会绑定每个类上，这个类会在容器中创建对象
- 按需加载所有自动配置项
  - 非常多的starter
  - 引入了哪些场景这个场景的自动配置才会开启
  - SpringBoot所有的自动配置功能都在 spring-boot-autoconfigure 包里面

### 2、容器功能

#### 2.1、组件添加

##### 1、@Configuration、@Bean、@Component、@Controller、@Service、@Repository

- 基本使用
- **Full模式与Lite模式**
  - 示例
  - 最佳实战
    - 配置类组件之间无依赖关系用Lite模式加速容器启动过程，减少判断
    - 配置类组件之间有依赖关系，方法会被调用得到之前单实例组件，用Full模式


```java
#############################Configuration使用示例######################################################
/**
 * 1、配置类里面使用@Bean标注在方法上给容器注册组件，默认也是单实例的
 * 2、配置类本身也是组件
 * 3、proxyBeanMethods：代理bean的方法
 *      Full(proxyBeanMethods = true)、【保证每个@Bean方法被调用多少次返回的组件都是单实例的】
 *      Lite(proxyBeanMethods = false)【每个@Bean方法被调用多少次返回的组件都是新创建的】
 *      组件依赖必须使用Full模式默认。其他默认是否Lite模式
 */
@Configuration(proxyBeanMethods = false) //告诉SpringBoot这是一个配置类 == 配置文件
public class MyConfig {

    /**
     * Full:外部无论对配置类中的这个组件注册方法调用多少次获取的都是之前注册容器中的单实例对象
     * @return
     */
    @Bean //给容器中添加组件。以方法名作为组件的id。返回类型就是组件类型。返回的值，就是组件在容器中的实例
    public User user01(){
        User zhangsan = new User("zhangsan", 18);
        //user组件依赖了Pet组件
        zhangsan.setPet(tomcatPet());
        return zhangsan;
    }

    @Bean("tom")
    public Pet tomcatPet(){
        return new Pet("tomcat");
    }
}


################################@Configuration测试代码如下########################################
@SpringBootConfiguration
@EnableAutoConfiguration
@ComponentScan("com.lsx.boot")
public class MainApplication {

    public static void main(String[] args) {
        //1、返回我们IOC容器
        ConfigurableApplicationContext run = SpringApplication.run(MainApplication.class, args);

        //2、查看容器里面的组件
        String[] names = run.getBeanDefinitionNames();
        for (String name : names) {
            System.out.println(name);
        }

        //3、从容器中获取组件

        Pet tom01 = run.getBean("tom", Pet.class);

        Pet tom02 = run.getBean("tom", Pet.class);

        System.out.println("组件："+(tom01 == tom02));


        //4、com.atguigu.boot.config.MyConfig$$EnhancerBySpringCGLIB$$51f1e1ca@1654a892
        MyConfig bean = run.getBean(MyConfig.class);
        System.out.println(bean);

        //如果@Configuration(proxyBeanMethods = true)代理对象调用方法。SpringBoot总会检查这个组件是否在容器中有。
        //保持组件单实例
        User user = bean.user01();
        User user1 = bean.user01();
        System.out.println(user == user1);


        User user01 = run.getBean("user01", User.class);
        Pet tom = run.getBean("tom", Pet.class);

        System.out.println("用户的宠物："+(user01.getPet() == tom));
    }
}
```

> ps：这些在Spring中有做过讲解，如果Spring是面向配置文件编程，SpringBoot就是面向注解编程，可以回头看看之前的笔记。

##### 2、@ComponentScan、@Import

```java
 /** 
 *		@Import({User.class, DBHelper.class})
 *      给容器中自动创建出这两个类型的组件、默认组件的名字就是全类名
 */

@Import({User.class, DBHelper.class})
@Configuration(proxyBeanMethods = false) //告诉SpringBoot这是一个配置类 == 配置文件
public class MyConfig {
}
```

@Import 高级用法： https://www.bilibili.com/video/BV1gW411W7wy?p=8

>@ComponentScan注解就是指定扫描bean/pojo包下的类

##### 3、@Conditional

条件装配：满足Conditional指定的条件，则进行组件注入

![img](assets/1602835786727-28b6f936-62f5-4fd6-a6c5-ae690bd1e31d.png)

```java
=====================测试条件装配==========================
@Configuration(proxyBeanMethods = false) //告诉SpringBoot这是一个配置类 == 配置文件
//@ConditionalOnBean(name = "tom") // 如果容器中已经有了bean id为tom的，下面的@Bean才会生效
@ConditionalOnMissingBean(name = "tom") //如果容器中没有bean id为tom的，下面的@Bean才会生效
public class MyConfig {


    /**
     * Full:外部无论对配置类中的这个组件注册方法调用多少次获取的都是之前注册容器中的单实例对象
     * @return
     */

    @Bean //给容器中添加组件。以方法名作为组件的id。返回类型就是组件类型。返回的值，就是组件在容器中的实例
    public User user01(){
        User zhangsan = new User("zhangsan", 18);
        //user组件依赖了Pet组件
        zhangsan.setPet(tomcatPet());
        return zhangsan;
    }

    @Bean("tom22")
    public Pet tomcatPet(){
        return new Pet("tomcat");
    }
}

public static void main(String[] args) {
        //1、返回我们IOC容器
        ConfigurableApplicationContext run = SpringApplication.run(MainApplication.class, args);

        //2、查看容器里面的组件
        String[] names = run.getBeanDefinitionNames();
        for (String name : names) {
            System.out.println(name);
        }

        boolean tom = run.containsBean("tom");
        System.out.println("容器中Tom组件："+tom);

        boolean user01 = run.containsBean("user01");
        System.out.println("容器中user01组件："+user01);

        boolean tom22 = run.containsBean("tom22");
        System.out.println("容器中tom22组件："+tom22);


    }
```

#### 2.2、原生配置文件引入

##### 1、@ImportResource

```xml
======================beans.xml=========================
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xmlns:context="http://www.springframework.org/schema/context"
       xsi:schemaLocation="http://www.springframework.org/schema/beans http://www.springframework.org/schema/beans/spring-beans.xsd http://www.springframework.org/schema/context https://www.springframework.org/schema/context/spring-context.xsd">

    <bean id="haha" class="com.atguigu.boot.bean.User">
        <property name="name" value="zhangsan"></property>
        <property name="age" value="18"></property>
    </bean>

    <bean id="hehe" class="com.atguigu.boot.bean.Pet">
        <property name="name" value="tomcat"></property>
    </bean>
</beans>
======================@Configuration=========================
@ImportResource("classpath:beans.xml")
public class MyConfig {}

======================测试=================
        boolean haha = run.containsBean("haha");
        boolean hehe = run.containsBean("hehe");
        System.out.println("haha："+haha);//true
        System.out.println("hehe："+hehe);//true
```

> 加载Spring中已有的beans.xml配置文件信息

#### 2.3、配置绑定 

如何使用Java读取到properties文件中的内容，并且把它封装到JavaBean中，以供随时使用；

```java
public class getProperties {
     public static void main(String[] args) throws FileNotFoundException, IOException {
         Properties pps = new Properties();
         pps.load(new FileInputStream("a.properties"));
         Enumeration enum1 = pps.propertyNames();//得到配置文件的名字
         while(enum1.hasMoreElements()) {
             String strKey = (String) enum1.nextElement();
             String strValue = pps.getProperty(strKey);
             System.out.println(strKey + "=" + strValue);
             //封装到JavaBean。
         }
     }
 }
```

##### 1、@ConfigurationProperties

```java
/**
 * 只有在容器中的组件，才会拥有SpringBoot提供的强大功能
 */
@Component
@ConfigurationProperties(prefix = "mycar")
public class Car {

    private String brand;
    private Integer price;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", price=" + price +
                '}';
    }
}
```

application.properties

```properties
mycar.brand=BYD
mycar.price=100000
```

##### 2、@EnableConfigurationProperties + @ConfigurationProperties + @Configuration

上面对 `Car` 类进行了一个 `@Component` 注解，如果不想添加该注解，还可以使用@EnableConfigurationProperties和@Configuration

Car.java

```java
@Data
@AllArgsConstructor
@NoArgsConstructor
//@Component // 将Car类放入到容器中，只有在容器中的组件，才会拥有SpringBoot提供的强大功能
@ConfigurationProperties(prefix = "mycar")//
public class Car {
    private String brand;
    private Integer price;

}

```

MyConfig.java

```java
@Configuration // 相当于Spring 里创建了一个beans.xml文件
@EnableConfigurationProperties(Car.class)
public class MyConfig {
	......
}
```

##### 3、@Component + @ConfigurationProperties

```java
@EnableConfigurationProperties(Car.class)
//1、开启Car配置绑定功能
//2、把这个Car这个组件自动注册到容器中
public class MyConfig {
}
```

### 3、自动配置原理入门

#### 3.1、引导加载自动配置类

```java
@SpringBootConfiguration
@EnableAutoConfiguration
@ComponentScan(excludeFilters = { @Filter(type = FilterType.CUSTOM, classes = TypeExcludeFilter.class),
		@Filter(type = FilterType.CUSTOM, classes = AutoConfigurationExcludeFilter.class) })
public @interface SpringBootApplication{}

======================
```

##### 1、@SpringBootConfiguration

@Configuration。代表当前是一个配置类

##### 2、@ComponentScan

指定扫描哪些，Spring注解；

##### 3、@EnableAutoConfiguration

```java
@AutoConfigurationPackage
@Import(AutoConfigurationImportSelector.class)
public @interface EnableAutoConfiguration {}
```

###### 1、@AutoConfigurationPackage

自动配置包？指定了默认的包规则

```java
@Import(AutoConfigurationPackages.Registrar.class)  //给容器中导入一个组件
public @interface AutoConfigurationPackage {}

//利用Registrar给容器中导入一系列组件
//将指定的一个包下的所有组件导入进来？MainApplication 所在包下。
```

###### 2、@Import(AutoConfigurationImportSelector.class)

**此为视频中的SpringBoot2.3.4源码**

```java
1、利用getAutoConfigurationEntry(annotationMetadata);给容器中批量导入一些组件
2、调用List<String> configurations = getCandidateConfigurations(annotationMetadata, attributes)获取到所有需要导入到容器中的配置类
3、利用工厂加载 Map<String, List<String>> loadSpringFactories(@Nullable ClassLoader classLoader)；得到所有的组件
4、从META-INF/spring.factories位置来加载一个文件。
	默认扫描我们当前系统里面所有META-INF/spring.factories位置的文件
    spring-boot-autoconfigure-2.3.4.RELEASE.jar包里面也有META-INF/spring.factories
    
```

![img](assets/1602845382065-5c41abf5-ee10-4c93-89e4-2a9b831c3ceb.png)

**SpringBoot2.7源码**

~~~java
//SpringBoot2.7.x将autoconfigure配置组件放入到org.springframework.boot.autoconfigure.AutoConfiguration.imports文件中
// 通过此方法获得所有配置组件信息
ImportCandidates.load(AutoConfiguration.class, getBeanClassLoader()).forEach(configurations::add);
~~~

![image-20250929221315302](assets/image-20250929221315302.png)

~~~xml
<!--org.springframework.boot.autoconfigure.AutoConfiguration.imports文件-->
org.springframework.boot.autoconfigure.admin.SpringApplicationAdminJmxAutoConfiguration
org.springframework.boot.autoconfigure.aop.AopAutoConfiguration
org.springframework.boot.autoconfigure.amqp.RabbitAutoConfiguration
org.springframework.boot.autoconfigure.batch.BatchAutoConfiguration
org.springframework.boot.autoconfigure.cache.CacheAutoConfiguration
org.springframework.boot.autoconfigure.cassandra.CassandraAutoConfiguration
org.springframework.boot.autoconfigure.context.ConfigurationPropertiesAutoConfiguration
org.springframework.boot.autoconfigure.context.LifecycleAutoConfiguration
org.springframework.boot.autoconfigure.context.MessageSourceAutoConfiguration
org.springframework.boot.autoconfigure.context.PropertyPlaceholderAutoConfiguration
org.springframework.boot.autoconfigure.couchbase.CouchbaseAutoConfiguration
org.springframework.boot.autoconfigure.dao.PersistenceExceptionTranslationAutoConfiguration
org.springframework.boot.autoconfigure.data.cassandra.CassandraDataAutoConfiguration
org.springframework.boot.autoconfigure.data.cassandra.CassandraReactiveDataAutoConfiguration
org.springframework.boot.autoconfigure.data.cassandra.CassandraReactiveRepositoriesAutoConfiguration
org.springframework.boot.autoconfigure.data.cassandra.CassandraRepositoriesAutoConfiguration
org.springframework.boot.autoconfigure.data.couchbase.CouchbaseDataAutoConfiguration
org.springframework.boot.autoconfigure.data.couchbase.CouchbaseReactiveDataAutoConfiguration
org.springframework.boot.autoconfigure.data.couchbase.CouchbaseReactiveRepositoriesAutoConfiguration
org.springframework.boot.autoconfigure.data.couchbase.CouchbaseRepositoriesAutoConfiguration
org.springframework.boot.autoconfigure.data.elasticsearch.ElasticsearchDataAutoConfiguration
org.springframework.boot.autoconfigure.data.elasticsearch.ElasticsearchRepositoriesAutoConfiguration
org.springframework.boot.autoconfigure.data.elasticsearch.ReactiveElasticsearchRepositoriesAutoConfiguration
org.springframework.boot.autoconfigure.data.elasticsearch.ReactiveElasticsearchRestClientAutoConfiguration
org.springframework.boot.autoconfigure.data.jdbc.JdbcRepositoriesAutoConfiguration
org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration
org.springframework.boot.autoconfigure.data.ldap.LdapRepositoriesAutoConfiguration
org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration
org.springframework.boot.autoconfigure.data.mongo.MongoReactiveDataAutoConfiguration
org.springframework.boot.autoconfigure.data.mongo.MongoReactiveRepositoriesAutoConfiguration
org.springframework.boot.autoconfigure.data.mongo.MongoRepositoriesAutoConfiguration
org.springframework.boot.autoconfigure.data.neo4j.Neo4jDataAutoConfiguration
org.springframework.boot.autoconfigure.data.neo4j.Neo4jReactiveDataAutoConfiguration
org.springframework.boot.autoconfigure.data.neo4j.Neo4jReactiveRepositoriesAutoConfiguration
org.springframework.boot.autoconfigure.data.neo4j.Neo4jRepositoriesAutoConfiguration
org.springframework.boot.autoconfigure.data.r2dbc.R2dbcDataAutoConfiguration
org.springframework.boot.autoconfigure.data.r2dbc.R2dbcRepositoriesAutoConfiguration
org.springframework.boot.autoconfigure.data.redis.RedisAutoConfiguration
org.springframework.boot.autoconfigure.data.redis.RedisReactiveAutoConfiguration
org.springframework.boot.autoconfigure.data.redis.RedisRepositoriesAutoConfiguration
org.springframework.boot.autoconfigure.data.rest.RepositoryRestMvcAutoConfiguration
org.springframework.boot.autoconfigure.data.web.SpringDataWebAutoConfiguration
org.springframework.boot.autoconfigure.elasticsearch.ElasticsearchRestClientAutoConfiguration
org.springframework.boot.autoconfigure.flyway.FlywayAutoConfiguration
org.springframework.boot.autoconfigure.freemarker.FreeMarkerAutoConfiguration
org.springframework.boot.autoconfigure.graphql.GraphQlAutoConfiguration
org.springframework.boot.autoconfigure.graphql.data.GraphQlReactiveQueryByExampleAutoConfiguration
org.springframework.boot.autoconfigure.graphql.data.GraphQlReactiveQuerydslAutoConfiguration
org.springframework.boot.autoconfigure.graphql.data.GraphQlQueryByExampleAutoConfiguration
org.springframework.boot.autoconfigure.graphql.data.GraphQlQuerydslAutoConfiguration
org.springframework.boot.autoconfigure.graphql.reactive.GraphQlWebFluxAutoConfiguration
org.springframework.boot.autoconfigure.graphql.rsocket.GraphQlRSocketAutoConfiguration
org.springframework.boot.autoconfigure.graphql.rsocket.RSocketGraphQlClientAutoConfiguration
org.springframework.boot.autoconfigure.graphql.security.GraphQlWebFluxSecurityAutoConfiguration
org.springframework.boot.autoconfigure.graphql.security.GraphQlWebMvcSecurityAutoConfiguration
org.springframework.boot.autoconfigure.graphql.servlet.GraphQlWebMvcAutoConfiguration
org.springframework.boot.autoconfigure.groovy.template.GroovyTemplateAutoConfiguration
org.springframework.boot.autoconfigure.gson.GsonAutoConfiguration
org.springframework.boot.autoconfigure.h2.H2ConsoleAutoConfiguration
org.springframework.boot.autoconfigure.hateoas.HypermediaAutoConfiguration
org.springframework.boot.autoconfigure.hazelcast.HazelcastAutoConfiguration
org.springframework.boot.autoconfigure.hazelcast.HazelcastJpaDependencyAutoConfiguration
org.springframework.boot.autoconfigure.http.HttpMessageConvertersAutoConfiguration
org.springframework.boot.autoconfigure.http.codec.CodecsAutoConfiguration
org.springframework.boot.autoconfigure.influx.InfluxDbAutoConfiguration
org.springframework.boot.autoconfigure.info.ProjectInfoAutoConfiguration
org.springframework.boot.autoconfigure.integration.IntegrationAutoConfiguration
org.springframework.boot.autoconfigure.jackson.JacksonAutoConfiguration
org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration
org.springframework.boot.autoconfigure.jdbc.JdbcTemplateAutoConfiguration
org.springframework.boot.autoconfigure.jdbc.JndiDataSourceAutoConfiguration
org.springframework.boot.autoconfigure.jdbc.XADataSourceAutoConfiguration
org.springframework.boot.autoconfigure.jdbc.DataSourceTransactionManagerAutoConfiguration
org.springframework.boot.autoconfigure.jms.JmsAutoConfiguration
org.springframework.boot.autoconfigure.jmx.JmxAutoConfiguration
org.springframework.boot.autoconfigure.jms.JndiConnectionFactoryAutoConfiguration
org.springframework.boot.autoconfigure.jms.activemq.ActiveMQAutoConfiguration
org.springframework.boot.autoconfigure.jms.artemis.ArtemisAutoConfiguration
org.springframework.boot.autoconfigure.jersey.JerseyAutoConfiguration
org.springframework.boot.autoconfigure.jooq.JooqAutoConfiguration
org.springframework.boot.autoconfigure.jsonb.JsonbAutoConfiguration
org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration
org.springframework.boot.autoconfigure.availability.ApplicationAvailabilityAutoConfiguration
org.springframework.boot.autoconfigure.ldap.embedded.EmbeddedLdapAutoConfiguration
org.springframework.boot.autoconfigure.ldap.LdapAutoConfiguration
org.springframework.boot.autoconfigure.liquibase.LiquibaseAutoConfiguration
org.springframework.boot.autoconfigure.mail.MailSenderAutoConfiguration
org.springframework.boot.autoconfigure.mail.MailSenderValidatorAutoConfiguration
org.springframework.boot.autoconfigure.mongo.embedded.EmbeddedMongoAutoConfiguration
org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration
org.springframework.boot.autoconfigure.mongo.MongoReactiveAutoConfiguration
org.springframework.boot.autoconfigure.mustache.MustacheAutoConfiguration
org.springframework.boot.autoconfigure.neo4j.Neo4jAutoConfiguration
org.springframework.boot.autoconfigure.netty.NettyAutoConfiguration
org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration
org.springframework.boot.autoconfigure.quartz.QuartzAutoConfiguration
org.springframework.boot.autoconfigure.r2dbc.R2dbcAutoConfiguration
org.springframework.boot.autoconfigure.r2dbc.R2dbcTransactionManagerAutoConfiguration
org.springframework.boot.autoconfigure.rsocket.RSocketMessagingAutoConfiguration
org.springframework.boot.autoconfigure.rsocket.RSocketRequesterAutoConfiguration
org.springframework.boot.autoconfigure.rsocket.RSocketServerAutoConfiguration
org.springframework.boot.autoconfigure.rsocket.RSocketStrategiesAutoConfiguration
org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration
org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration
org.springframework.boot.autoconfigure.security.servlet.SecurityFilterAutoConfiguration
org.springframework.boot.autoconfigure.security.reactive.ReactiveSecurityAutoConfiguration
org.springframework.boot.autoconfigure.security.reactive.ReactiveUserDetailsServiceAutoConfiguration
org.springframework.boot.autoconfigure.security.rsocket.RSocketSecurityAutoConfiguration
org.springframework.boot.autoconfigure.security.saml2.Saml2RelyingPartyAutoConfiguration
org.springframework.boot.autoconfigure.sendgrid.SendGridAutoConfiguration
org.springframework.boot.autoconfigure.session.SessionAutoConfiguration
org.springframework.boot.autoconfigure.security.oauth2.client.servlet.OAuth2ClientAutoConfiguration
org.springframework.boot.autoconfigure.security.oauth2.client.reactive.ReactiveOAuth2ClientAutoConfiguration
org.springframework.boot.autoconfigure.security.oauth2.resource.servlet.OAuth2ResourceServerAutoConfiguration
org.springframework.boot.autoconfigure.security.oauth2.resource.reactive.ReactiveOAuth2ResourceServerAutoConfiguration
org.springframework.boot.autoconfigure.solr.SolrAutoConfiguration
org.springframework.boot.autoconfigure.sql.init.SqlInitializationAutoConfiguration
org.springframework.boot.autoconfigure.task.TaskExecutionAutoConfiguration
org.springframework.boot.autoconfigure.task.TaskSchedulingAutoConfiguration
org.springframework.boot.autoconfigure.thymeleaf.ThymeleafAutoConfiguration
org.springframework.boot.autoconfigure.transaction.TransactionAutoConfiguration
org.springframework.boot.autoconfigure.transaction.jta.JtaAutoConfiguration
org.springframework.boot.autoconfigure.validation.ValidationAutoConfiguration
org.springframework.boot.autoconfigure.web.client.RestTemplateAutoConfiguration
org.springframework.boot.autoconfigure.web.embedded.EmbeddedWebServerFactoryCustomizerAutoConfiguration
org.springframework.boot.autoconfigure.web.reactive.HttpHandlerAutoConfiguration
org.springframework.boot.autoconfigure.web.reactive.ReactiveMultipartAutoConfiguration
org.springframework.boot.autoconfigure.web.reactive.ReactiveWebServerFactoryAutoConfiguration
org.springframework.boot.autoconfigure.web.reactive.WebFluxAutoConfiguration
org.springframework.boot.autoconfigure.web.reactive.WebSessionIdResolverAutoConfiguration
org.springframework.boot.autoconfigure.web.reactive.error.ErrorWebFluxAutoConfiguration
org.springframework.boot.autoconfigure.web.reactive.function.client.ClientHttpConnectorAutoConfiguration
org.springframework.boot.autoconfigure.web.reactive.function.client.WebClientAutoConfiguration
org.springframework.boot.autoconfigure.web.servlet.DispatcherServletAutoConfiguration
org.springframework.boot.autoconfigure.web.servlet.ServletWebServerFactoryAutoConfiguration
org.springframework.boot.autoconfigure.web.servlet.error.ErrorMvcAutoConfiguration
org.springframework.boot.autoconfigure.web.servlet.HttpEncodingAutoConfiguration
org.springframework.boot.autoconfigure.web.servlet.MultipartAutoConfiguration
org.springframework.boot.autoconfigure.web.servlet.WebMvcAutoConfiguration
org.springframework.boot.autoconfigure.websocket.reactive.WebSocketReactiveAutoConfiguration
org.springframework.boot.autoconfigure.websocket.servlet.WebSocketServletAutoConfiguration
org.springframework.boot.autoconfigure.websocket.servlet.WebSocketMessagingAutoConfiguration
org.springframework.boot.autoconfigure.webservices.WebServicesAutoConfiguration
org.springframework.boot.autoconfigure.webservices.client.WebServiceTemplateAutoConfiguration
~~~

#### 3.2、按需开启自动配置项

```java
虽然我们127个场景的所有自动配置启动的时候默认全部加载。xxxxAutoConfiguration
按照条件装配规则（@Conditional），最终会按需配置。
```

#### 3.3、修改默认配置

```java
@Bean
@ConditionalOnBean(MultipartResolver.class)  //容器中有这个类型组件
@ConditionalOnMissingBean(name = DispatcherServlet.MULTIPART_RESOLVER_BEAN_NAME) //容器中没有这个名字 multipartResolver 的组件
public MultipartResolver multipartResolver(MultipartResolver resolver) {
    //给@Bean标注的方法传入了对象参数，这个参数的值就会从容器中找。
    //SpringMVC multipartResolver。防止有些用户配置的文件上传解析器不符合规范
    // Detect if the user has created a MultipartResolver but named it incorrectly
    return resolver;
}
给容器中加入了文件上传解析器；
```

SpringBoot默认会在底层配好所有的组件。但是如果用户自己配置了以用户的优先

```java
@Bean
@ConditionalOnMissingBean
public CharacterEncodingFilter characterEncodingFilter() {
}
```

总结：

- SpringBoot先加载所有的自动配置类  xxxxxAutoConfiguration
- 每个自动配置类按照条件进行生效，默认都会绑定配置文件指定的值。xxxxProperties里面拿。xxxProperties和配置文件进行了绑定
- 生效的配置类就会给容器中装配很多组件
- 只要容器中有这些组件，相当于这些功能就有了
- 定制化配置
  - 用户直接自己@Bean替换底层的组件
  - 用户去看这个组件是获取的配置文件什么值就去修改。

**xxxxxAutoConfiguration ---> 组件  --->** **xxxxProperties里面拿值  ----> application.properties**

#### 3.4、最佳实践

- 引入场景依赖
  - https://docs.spring.io/spring-boot/docs/current/reference/html/using-spring-boot.html#using-boot-starter

- 查看自动配置了哪些（选做）
  - 自己分析，引入场景对应的自动配置一般都生效了
  - 配置文件中debug=true开启自动配置报告。Negative（不生效）\Positive（生效）

- 是否需要修改
  - 参照文档修改配置项
    - https://docs.spring.io/spring-boot/docs/current/reference/html/appendix-application-properties.html#common-application-properties

  - 自己分析。xxxxProperties绑定了配置文件的哪些。
  - 自定义加入或者替换组件
    - @Bean、@Component。。。

  - 自定义器  **XXXXXCustomizer**；
  - ......


### 4、开发小技巧

#### 4.1、Lombok

简化JavaBean开发

```xml
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>

idea中搜索安装lombok插件
===============================简化JavaBean开发===================================
@NoArgsConstructor
//@AllArgsConstructor
@Data
public class User {

    private String name;
    private Integer age;

    private Pet pet;

    public User(String name,Integer age){
        this.name = name;
        this.age = age;
    }
}


================================简化日志开发===================================
@Slf4j
@RestController
public class HelloController {
    @RequestMapping("/hello")
    public String handle01(@RequestParam("name") String name){
        
        log.info("请求进来了....");
        
        return "Hello, Spring Boot 2!"+"你好："+name;
    }
}
```

#### 4.2、dev-tools

```xml
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-devtools</artifactId>
            <optional>true</optional>
        </dependency>
```

项目或者页面修改以后：Ctrl+F9 可以直接重新编译项目（如果后端代码变了，会重启，如果静态页面变了，不会）；

> 不过现在都是前后端分离的架构

#### 4.3、Spring Initailizr（项目初始化向导）

##### 0、选择我们需要的开发场景

![img](assets/1602922147241-73fb2496-e795-4b5a-b909-a18c6011a028.png)

##### 1、自动依赖引入

![img](assets/1602921777330-8fc5c198-75da-4ff9-b82c-71ee3fe18af8.png)

##### 2、自动创建项目结构

![img](assets/1602921758313-5099fe18-4c7b-4417-bf6f-2f40b9028296.png)

##### 3、自动编写好主配置类

![img](assets/1602922039074-79e98aad-8158-4113-a7e7-305b57b0a6bf.png)

# 二、SpringBoot2核心技术-核心功能

## 01、配置文件

### 1、文件类型

#### 1.1、properties

同以前的properties用法

#### 1.2、yaml

##### 1.2.1、简介

YAML 是 "YAML Ain't Markup Language"（YAML 不是一种标记语言）的递归缩写。在开发的这种语言时，YAML 的意思其实是："Yet Another Markup Language"（仍是一种标记语言）。 

非常适合用来做以数据为中心的配置文件

##### 1.2.2、基本语法

- key: value；kv之间有空格
- 大小写敏感
- 使用缩进表示层级关系
- 缩进不允许使用tab，只允许空格
- 缩进的空格数不重要，只要相同层级的元素左对齐即可
- '#'表示注释
- 字符串无需加引号，如果要加，''与""表示字符串内容 会被 转义/不转义

##### 1.2.3、数据类型

- 字面量：单个的、不可再分的值。date、boolean、string、number、null

```yaml
k: v
```

- 对象：键值对的集合。map、hash、set、object 

```yaml
行内写法：  k: {k1:v1,k2:v2,k3:v3}
#或
k: 
	k1: v1
	k2: v2
	k3: v3
```

- 数组：一组按次序排列的值。array、list、queue

```yaml
行内写法：  k: [v1,v2,v3]
#或者
k:
 - v1
 - v2
 - v3
```

##### 1.2.4、示例

```java
@Data
public class Person {
	
	private String userName;
	private Boolean boss;
	private Date birth;
	private Integer age;
	private Pet pet;
	private String[] interests;
	private List<String> animal;
	private Map<String, Object> score;
	private Set<Double> salarys;
	private Map<String, List<Pet>> allPets;
}

@Data
public class Pet {
	private String name;
	private Double weight;
}
```



```yaml
# yaml表示以上对象
person:
  # private String userName;
  userName: "zhangsan \n"
  # private Boolean boss;
  boss: false
  # private Date birth;
  birth: 2019/12/12 20:12:33
  # private Integer age;
  age: 18
  # private Pet pet;
  pet:
    name: tomcat
    weight: 23.4
  # private String[] interests;
  interests: [篮球,游泳]
  # private List<String> animal;
  animal:
    - 阿猫
    - 阿狗
  # private Map<String, Object> score;
  score:
    english:  # key
      first: 30 # value
      second: 40
      third: 50
    math: [131,140,148]
    chinese: {first: 128,second: 136}
  # private Set<Double> salarys;
  salarys: [3999,4999.98,5999.99]
  # private Map<String, List<Pet>> allPets;
  allPets:
    sick:
      - {name: 阿猫}
      - {name: 阿🐕,weight: 47}
    health: [{name: mario,weight: 47}]
```

> 在`.yml` 配置文件中，`''`单引号表示字符串，`""`双引号会对特殊符进行处理（例如：\n 会自动换行）

### 2、配置提示

自定义的类和配置文件绑定一般没有提示。

```xml
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-configuration-processor</artifactId>
            <optional>true</optional>
        </dependency>


 <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
                <configuration>
                    <excludes>
                        <exclude>
                            <groupId>org.springframework.boot</groupId>
                            <artifactId>spring-boot-configuration-processor</artifactId>
                        </exclude>
                    </excludes>
                </configuration>
            </plugin>
        </plugins>
    </build>
```

## 02、Web开发

![img](E:/java学习/springboot/SpringBoot2/assets/1608701608750-77d03c43-c254-4132-acdf-843958446b27.png)

### 1、SpringMVC自动配置概览

Spring Boot provides auto-configuration for Spring MVC that **works well with most applications.(大多场景我们都无需自定义配置)**

The auto-configuration adds the following features on top of Spring’s defaults:

- Inclusion of `ContentNegotiatingViewResolver` and `BeanNameViewResolver` beans.
  - 内容协商视图解析器和BeanName视图解析器

- Support for serving static resources, including support for WebJars (covered [later in this document](https://docs.spring.io/spring-boot/docs/current/reference/html/spring-boot-features.html#boot-features-spring-mvc-static-content))).
  - 静态资源（包括webjars）

- Automatic registration of `Converter`, `GenericConverter`, and `Formatter` beans.
  - 自动注册 `Converter，GenericConverter，Formatter `

- Support for `HttpMessageConverters` (covered [later in this document](https://docs.spring.io/spring-boot/docs/current/reference/html/spring-boot-features.html#boot-features-spring-mvc-message-converters)).
  - 支持 `HttpMessageConverters` （后来我们配合内容协商理解原理）

- Automatic registration of `MessageCodesResolver` (covered [later in this document](https://docs.spring.io/spring-boot/docs/current/reference/html/spring-boot-features.html#boot-features-spring-message-codes)).
  - 自动注册 `MessageCodesResolver` （国际化用）

- Static `index.html` support.
  - 静态index.html 页支持

- Custom `Favicon` support (covered [later in this document](https://docs.spring.io/spring-boot/docs/current/reference/html/spring-boot-features.html#boot-features-spring-mvc-favicon)).（2.7.x以后已经取消）
  - 自定义 `Favicon`  

- Automatic use of a `ConfigurableWebBindingInitializer` bean (covered [later in this document](https://docs.spring.io/spring-boot/docs/current/reference/html/spring-boot-features.html#boot-features-spring-mvc-web-binding-initializer)).
  - 自动使用 `ConfigurableWebBindingInitializer` ，（DataBinder负责将请求数据绑定到JavaBean上）


> If you want to keep those Spring Boot MVC customizations and make more [MVC customizations](https://docs.spring.io/spring/docs/5.2.9.RELEASE/spring-framework-reference/web.html#mvc) (interceptors, formatters, view controllers, and other features), you can add your own `@Configuration` class of type `WebMvcConfigurer` but **without** `@EnableWebMvc`.

**不用@EnableWebMvc注解。使用** `@Configuration` **+** `WebMvcConfigurer` **自定义规则**

> If you want to provide custom instances of `RequestMappingHandlerMapping`, `RequestMappingHandlerAdapter`, or `ExceptionHandlerExceptionResolver`, and still keep the Spring Boot MVC customizations, you can declare a bean of type `WebMvcRegistrations` and use it to provide custom instances of those components.

**声明** `WebMvcRegistrations` **改变默认底层组件**

> If you want to take complete control of Spring MVC, you can add your own `@Configuration` annotated with `@EnableWebMvc`, or alternatively add your own `@Configuration`-annotated `DelegatingWebMvcConfiguration` as described in the Javadoc of `@EnableWebMvc`.

**使用**`@EnableWebMvc+@Configuration+DelegatingWebMvcConfiguration 全面接管SpringMVC`

### 2、简单功能分析

#### 2.1、静态资源访问

##### 1、静态资源目录

只要静态资源放在类路径下： called `/static` (or `/public` or `/resources` or `/META-INF/resources`

访问 ： 当前项目根路径/ + 静态资源名 



原理： 静态映射/**。

请求进来，先去找Controller看能不能处理。不能处理的所有请求又都交给静态资源处理器。静态资源也找不到则响应404页面

>整个寻找过程：Controller -> /META-INF/resources -> /resources -> /static -> /public    
>
>在这个过程中，只要有一步找到了，就会返回，否则报404

改变默认的静态资源路径

```yaml
spring:
  mvc:
    static-path-pattern: /res/**
  web:
    resources:
      static-locations: [classpath:/haha/]
```

##### 2、静态资源访问前缀

默认无前缀

```yaml
spring:
  mvc:
    static-path-pattern: /res/**
```

当前项目 + static-path-pattern + 静态资源名 = 静态资源文件夹下找

##### 3、webjar

自动映射 /[webjars](http://localhost:8080/webjars/jquery/3.5.1/jquery.js)/**

https://www.webjars.org/

```xml
<dependency>
    <groupId>org.webjars</groupId>
    <artifactId>jquery</artifactId>
    <version>3.5.1</version>
</dependency>
```

访问地址：[http://localhost:8080/webjars/**jquery/3.5.1/jquery.js**](http://localhost:8080/webjars/jquery/3.5.1/jquery.js)   后面地址要按照依赖里面的包路径

#### 2.2、欢迎页支持

- 静态资源路径下  index.html
  - 可以配置静态资源路径
  - 但是不可以配置静态资源的访问前缀。否则导致 index.html不能被默认访问


```yaml
spring:
#  mvc:
#    static-path-pattern: /res/**   这个会导致welcome page功能失效

  resources:
    static-locations: [classpath:/haha/]
```

- controller能处理/index

> 此时直接localhost:8080 就会直接访问到静态资源路径下的index.html文件

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
</head>
<body>
<h1>
  Hello MrSponge!!!
</h1>

</body>
</html>
```

![image-20240910151943094](E:/java学习/springboot/SpringBoot2/assets/image-20240910151943094.png)

#### 2.3、自定义 `Favicon`

favicon.ico 放在静态资源目录下即可。

```yaml
spring:
#  mvc:
#    static-path-pattern: /res/**   这个会导致 Favicon 功能失效
```

#### 2.4、静态资源配置原理

- SpringBoot启动默认加载  xxxAutoConfiguration 类（自动配置类）
- SpringMVC功能的自动配置类 WebMvcAutoConfiguration，生效

```java
@Configuration(proxyBeanMethods = false)
@ConditionalOnWebApplication(type = Type.SERVLET)
@ConditionalOnClass({ Servlet.class, DispatcherServlet.class, WebMvcConfigurer.class })
@ConditionalOnMissingBean(WebMvcConfigurationSupport.class)
@AutoConfigureOrder(Ordered.HIGHEST_PRECEDENCE + 10)
@AutoConfigureAfter({ DispatcherServletAutoConfiguration.class, TaskExecutionAutoConfiguration.class,
		ValidationAutoConfiguration.class })
public class WebMvcAutoConfiguration {}
```

- 给容器中配了什么。

```java
	@Configuration(proxyBeanMethods = false)
	@Import(EnableWebMvcConfiguration.class)
	@EnableConfigurationProperties({ WebMvcProperties.class, ResourceProperties.class })
	@Order(0)
	public static class WebMvcAutoConfigurationAdapter implements WebMvcConfigurer {}
```

- 配置文件的相关属性和xxx进行了绑定。WebMvcProperties==**spring.mvc**、ResourceProperties==**spring.resources**
- 2.7.18新版中ResourceProperties==**spring.resources**改为了ResourceProperties==**spring.web.resources**

##### 1、配置类只有一个有参构造器

```java
//有参构造器所有参数的值都会从容器中确定
//ResourceProperties resourceProperties；获取和spring.web.resources绑定的所有的值的对象
//WebMvcProperties mvcProperties 获取和spring.mvc绑定的所有的值的对象
//ListableBeanFactory beanFactory Spring的beanFactory
//HttpMessageConverters 找到所有的HttpMessageConverters
//ResourceHandlerRegistrationCustomizer 找到 资源处理器的自定义器。=========
//DispatcherServletPath  
//ServletRegistrationBean   给应用注册Servlet、Filter....
public WebMvcAutoConfigurationAdapter(ResourceProperties resourceProperties, WebMvcProperties mvcProperties,
            ListableBeanFactory beanFactory, ObjectProvider<HttpMessageConverters> messageConvertersProvider,
            ObjectProvider<ResourceHandlerRegistrationCustomizer> resourceHandlerRegistrationCustomizerProvider,
            ObjectProvider<DispatcherServletPath> dispatcherServletPath,
            ObjectProvider<ServletRegistrationBean<?>> servletRegistrations) {
        this.resourceProperties = resourceProperties;
        this.mvcProperties = mvcProperties;
        this.beanFactory = beanFactory;
        this.messageConvertersProvider = messageConvertersProvider;
        this.resourceHandlerRegistrationCustomizer = resourceHandlerRegistrationCustomizerProvider.getIfAvailable();
        this.dispatcherServletPath = dispatcherServletPath;
        this.servletRegistrations = servletRegistrations;
    }

//2.7.18版本的
public WebMvcAutoConfigurationAdapter(WebProperties webProperties, WebMvcProperties mvcProperties,
				ListableBeanFactory beanFactory, ObjectProvider<HttpMessageConverters> messageConvertersProvider,
				ObjectProvider<ResourceHandlerRegistrationCustomizer> resourceHandlerRegistrationCustomizerProvider,
				ObjectProvider<DispatcherServletPath> dispatcherServletPath,
				ObjectProvider<ServletRegistrationBean<?>> servletRegistrations) {
			this.resourceProperties = webProperties.getResources();
			this.mvcProperties = mvcProperties;
			this.beanFactory = beanFactory;
			this.messageConvertersProvider = messageConvertersProvider;
			this.resourceHandlerRegistrationCustomizer = resourceHandlerRegistrationCustomizerProvider.getIfAvailable();
			this.dispatcherServletPath = dispatcherServletPath;
			this.servletRegistrations = servletRegistrations;
			this.mvcProperties.checkConfiguration();
		}
```

##### 2、资源处理的默认规则

```java
@Override
		public void addResourceHandlers(ResourceHandlerRegistry registry) {
			if (!this.resourceProperties.isAddMappings()) {
				logger.debug("Default resource handling disabled");
				return;
			}
			Duration cachePeriod = this.resourceProperties.getCache().getPeriod();
			CacheControl cacheControl = this.resourceProperties.getCache().getCachecontrol().toHttpCacheControl();
			//webjars的规则
            if (!registry.hasMappingForPattern("/webjars/**")) {
				customizeResourceHandlerRegistration(registry.addResourceHandler("/webjars/**")
						.addResourceLocations("classpath:/META-INF/resources/webjars/")
						.setCachePeriod(getSeconds(cachePeriod)).setCacheControl(cacheControl));
			}
            
            //
			String staticPathPattern = this.mvcProperties.getStaticPathPattern();
			if (!registry.hasMappingForPattern(staticPathPattern)) {
				customizeResourceHandlerRegistration(registry.addResourceHandler(staticPathPattern)
						.addResourceLocations(getResourceLocations(this.resourceProperties.getStaticLocations()))
						.setCachePeriod(getSeconds(cachePeriod)).setCacheControl(cacheControl));
			}
		}
```

```yml
spring:
#  mvc:
#    static-path-pattern: /res/**

  resources:
    add-mappings: false   禁用所有静态资源规则
```

```java
@ConfigurationProperties(prefix = "spring.resources", ignoreUnknownFields = false)
public class ResourceProperties {

	private static final String[] CLASSPATH_RESOURCE_LOCATIONS = { "classpath:/META-INF/resources/",
			"classpath:/resources/", "classpath:/static/", "classpath:/public/" };

	/**
	 * Locations of static resources. Defaults to classpath:[/META-INF/resources/,
	 * /resources/, /static/, /public/].
	 */
	private String[] staticLocations = CLASSPATH_RESOURCE_LOCATIONS;
```

##### 3、欢迎页的处理规则

```java
	HandlerMapping：处理器映射。保存了每一个Handler能处理哪些请求。	

	@Bean
		public WelcomePageHandlerMapping welcomePageHandlerMapping(ApplicationContext applicationContext,
				FormattingConversionService mvcConversionService, ResourceUrlProvider mvcResourceUrlProvider) {
			WelcomePageHandlerMapping welcomePageHandlerMapping = new WelcomePageHandlerMapping(
					new TemplateAvailabilityProviders(applicationContext), applicationContext, getWelcomePage(),
					this.mvcProperties.getStaticPathPattern());
			welcomePageHandlerMapping.setInterceptors(getInterceptors(mvcConversionService, mvcResourceUrlProvider));
			welcomePageHandlerMapping.setCorsConfigurations(getCorsConfigurations());
			return welcomePageHandlerMapping;
		}

	WelcomePageHandlerMapping(TemplateAvailabilityProviders templateAvailabilityProviders,
			ApplicationContext applicationContext, Optional<Resource> welcomePage, String staticPathPattern) {
		if (welcomePage.isPresent() && "/**".equals(staticPathPattern)) {
            //要用欢迎页功能，必须是/**
			logger.info("Adding welcome page: " + welcomePage.get());
			setRootViewName("forward:index.html");
		}
		else if (welcomeTemplateExists(templateAvailabilityProviders, applicationContext)) {
            // 调用Controller  /index
			logger.info("Adding welcome page template: index");
			setRootViewName("index");
		}
	}
```

##### 4、favicon

浏览器会发送 /favicon.ico 请求获取到图标，整个session期间不再获取

### 3、请求参数处理

#### 0、请求映射

##### 1、rest使用与原理

- @xxxMapping；
- Rest风格支持（*使用**HTTP**请求方式动词来表示对资源的操作*）
  - *以前：/getUser*  *获取用户*    */deleteUser* *删除用户*   */editUser*  *修改用户*      */saveUser* *保存用户*
  - *现在： /user*    *GET-获取用户*    *DELETE-删除用户*     *PUT-修改用户*      *POST-保存用户*
  - 核心Filter；HiddenHttpMethodFilter
    - 用法： 表单method=post，隐藏域 _method=put
  - SpringBoot中手动开启
  - 扩展：如何把_method 这个名字换成我们自己喜欢的。


```java
@RequestMapping(value = "/user",method = RequestMethod.GET)
public String getUser(){
    return "GET-张三";
}

@RequestMapping(value = "/user",method = RequestMethod.POST)
public String saveUser(){
    return "POST-张三";
}


@RequestMapping(value = "/user",method = RequestMethod.PUT)
public String putUser(){
    return "PUT-张三";
}

@RequestMapping(value = "/user",method = RequestMethod.DELETE)
public String deleteUser(){
    return "DELETE-张三";
}


@Bean
@ConditionalOnMissingBean(HiddenHttpMethodFilter.class)
@ConditionalOnProperty(prefix = "spring.mvc.hiddenmethod.filter", name = "enabled", matchIfMissing = false)
public OrderedHiddenHttpMethodFilter hiddenHttpMethodFilter() {
    return new OrderedHiddenHttpMethodFilter();
}


//自定义filter
@Bean
public HiddenHttpMethodFilter hiddenHttpMethodFilter(){
    HiddenHttpMethodFilter methodFilter = new HiddenHttpMethodFilter();
    methodFilter.setMethodParam("_m");
    return methodFilter;
}
```

Rest原理（表单提交要使用REST的时候）

- 表单提交会带上**_method=PUT**
- **请求过来被**HiddenHttpMethodFilter拦截
  - 请求是否正常，并且是POST
    - 获取到**_method**的值。
    - 兼容以下请求；**PUT**.**DELETE**.**PATCH**
    - **原生request（post），包装模式requesWrapper重写了getMethod方法，返回的是传入的值。**
    - **过滤器链放行的时候用wrapper。以后的方法调用getMethod是调用requesWrapper的。**


**Rest使用客户端工具，**

- 如PostMan直接发送Put、delete等方式请求，无需Filter。

```yaml
spring:
  mvc:
    hiddenmethod:
      filter:
        enabled: true   #开启页面表单的Rest功能
```

##### 2、请求映射原理

![img](E:/java学习/springboot/SpringBoot2/assets/1603181171918-b8acfb93-4914-4208-9943-b37610e93864.png)

SpringMVC功能分析都从 org.springframework.web.servlet.DispatcherServlet-》doDispatch（）

```java
protected void doDispatch(HttpServletRequest request, HttpServletResponse response) throws Exception {
		HttpServletRequest processedRequest = request;
		HandlerExecutionChain mappedHandler = null;
		boolean multipartRequestParsed = false;

		WebAsyncManager asyncManager = WebAsyncUtils.getAsyncManager(request);

		try {
			ModelAndView mv = null;
			Exception dispatchException = null;

			try {
				processedRequest = checkMultipart(request);
				multipartRequestParsed = (processedRequest != request);

				// 找到当前请求使用哪个Handler（Controller的方法）处理
				mappedHandler = getHandler(processedRequest);
                
                //HandlerMapping：处理器映射。/xxx->>xxxx
```

![img](E:/java学习/springboot/SpringBoot2/assets/1603181460034-ba25f3c0-9cfd-4432-8949-3d1dd88d8b12.png)

**RequestMappingHandlerMapping**：保存了所有@RequestMapping 和handler的映射规则。

![img](E:/java学习/springboot/SpringBoot2/assets/1603181662070-9e526de8-fd78-4a02-9410-728f059d6aef.png)

所有的请求映射都在HandlerMapping中。

- SpringBoot自动配置欢迎页的 WelcomePageHandlerMapping 。访问 /能访问到index.html；
- SpringBoot自动配置了默认 的 RequestMappingHandlerMapping
- 请求进来，挨个尝试所有的HandlerMapping看是否有请求信息。
  - 如果有就找到这个请求对应的handler
  - 如果没有就是下一个 HandlerMapping

- 我们需要一些自定义的映射处理，我们也可以自己给容器中放**HandlerMapping**。自定义 **HandlerMapping**

```java
	protected HandlerExecutionChain getHandler(HttpServletRequest request) throws Exception {
		if (this.handlerMappings != null) {
			for (HandlerMapping mapping : this.handlerMappings) {
				HandlerExecutionChain handler = mapping.getHandler(request);
				if (handler != null) {
					return handler;
				}
			}
		}
		return null;
	}
```

#### 1、普通参数与基本注解

##### 1.1、注解：

@PathVariable：表示方法参数应绑定到 **URI模板变量**的注解。支持RequestMapping注释处理程序方法。如果方法参数是Map<String, String>，则用所有路径变量名和值填充映射。

@RequestHeader：表示方法参数应该绑定到 **web请求标头**的注解。支持Spring MVC和Spring WebFlux.d中的带注释的处理程序方法如果方法参数是Map<String, String>， MultiValueMap<String, String>，或HttpHeaders，那么映射将被填充所有报头名称和值。

@ModelAttribute

@RequestParam：表示方法参数应该绑定到 **web请求参数**的注解。

@MatrixVariable:

@CookieValue：表示方法参数应该绑定到 **HTTP cookie**的注解。该方法参数可以声明为类型{@link javax.servlet.http.Cookie}或者是cookie值类型(String、int等)。（不是所有的请求都会带cookie，如果没有，页面会报错的）

> ？？？一般程序如何实现cookie校验免登录的？？？

@RequestBody：表示方法参数的注解应该绑定到 **web请求的主体上**（即表单数据/POST请求才会用到）。请求主体通过HttpMessageConverter传递，以根据请求的内容类型解析方法参数。另外，还可以为参数加上@Valid注解，实现自动验证。

@RequestAttribute：表示方法参数应该绑定到 **request域属性**。

```java
@RestController
public class ParameterTestController {


    //  car/2/owner/zhangsan
    @GetMapping("/car/{id}/owner/{username}")
    public Map<String,Object> getCar(@PathVariable("id") Integer id,
                                     @PathVariable("username") String name,
                                     @PathVariable Map<String,String> pv,
                                     @RequestHeader("User-Agent") String userAgent,
                                     @RequestHeader Map<String,String> header,
                                     @RequestParam("age") Integer age,
                                     @RequestParam("inters") List<String> inters,
                                     @RequestParam Map<String,String> params,
                                     @CookieValue("_ga") String _ga,
                                     @CookieValue("_ga") Cookie cookie){


        Map<String,Object> map = new HashMap<>();

//        map.put("id",id);
//        map.put("name",name);
//        map.put("pv",pv);
//        map.put("userAgent",userAgent);
//        map.put("headers",header);
        map.put("age",age);
        map.put("inters",inters);
        map.put("params",params);
        map.put("_ga",_ga);
        System.out.println(cookie.getName()+"===>"+cookie.getValue());
        return map;
    }


    @PostMapping("/save")
    public Map postMethod(@RequestBody String content){
        Map<String,Object> map = new HashMap<>();
        map.put("content",content);
        return map;
    }


    //1、语法： 请求路径：/cars/sell;low=34;brand=byd,audi,yd
    //2、SpringBoot默认是禁用了矩阵变量的功能
    //      手动开启：原理。对于路径的处理。UrlPathHelper进行解析。
    //              removeSemicolonContent（移除分号内容）支持矩阵变量的
    //3、矩阵变量必须有url路径变量才能被解析
    @GetMapping("/cars/{path}")
    public Map carsSell(@MatrixVariable("low") Integer low,
                        @MatrixVariable("brand") List<String> brand,
                        @PathVariable("path") String path){
        Map<String,Object> map = new HashMap<>();

        map.put("low",low);
        map.put("brand",brand);
        map.put("path",path);
        return map;
    }

    // /boss/1;age=20/2;age=10

    @GetMapping("/boss/{bossId}/{empId}")
    public Map boss(@MatrixVariable(value = "age",pathVar = "bossId") Integer bossAge,
                    @MatrixVariable(value = "age",pathVar = "empId") Integer empAge){
        Map<String,Object> map = new HashMap<>();

        map.put("bossAge",bossAge);
        map.put("empAge",empAge);
        return map;

    }

}
```

##### 1.2、Servlet API：

WebRequest、ServletRequest、MultipartRequest、 HttpSession、javax.servlet.http.PushBuilder、Principal、InputStream、Reader、HttpMethod、Locale、TimeZone、ZoneId

**ServletRequestMethodArgumentResolver  以上的部分参数**

```java
@Override
public boolean supportsParameter(MethodParameter parameter) {
    Class<?> paramType = parameter.getParameterType();
    return (WebRequest.class.isAssignableFrom(paramType) ||
            ServletRequest.class.isAssignableFrom(paramType) ||
            MultipartRequest.class.isAssignableFrom(paramType) ||
            HttpSession.class.isAssignableFrom(paramType) ||
            (pushBuilder != null && pushBuilder.isAssignableFrom(paramType)) ||
            Principal.class.isAssignableFrom(paramType) ||
            InputStream.class.isAssignableFrom(paramType) ||
            Reader.class.isAssignableFrom(paramType) ||
            HttpMethod.class == paramType ||
            Locale.class == paramType ||
            TimeZone.class == paramType ||
            ZoneId.class == paramType);
}
```

##### 1.3、复杂参数：

**Map**、**Model（map、model里面的数据会被放在request的请求域  request.setAttribute）、**Errors/BindingResult、**RedirectAttributes（ 重定向携带数据）**、**ServletResponse（response）**、SessionStatus、UriComponentsBuilder、ServletUriComponentsBuilder

```java
Map<String,Object> map,  Model model, HttpServletRequest request 都是可以给request域中放数据，
request.getAttribute();// 获取request域中的属性
```

**Map、Model类型的参数**，会返回 mavContainer.getModel（）；---> BindingAwareModelMap 是Model 也是Map

**mavContainer**.getModel(); 获取到值的

![img](./assets/1603271442869-63b4c3c7-c721-4074-987d-cbe5999273ae.png)

![img](E:/java学习/springboot/SpringBoot2/assets/1603271678813-d8e1a1e5-94fa-412c-a7f1-6f27174fd127.png)

![img](/assets/1603271813894-037be041-92a5-49af-a49c-c350b3dd587a.png)

##### 1.4、自定义对象参数：

可以自动类型转换与格式化，可以级联封装。

```java
/**
 *     姓名： <input name="userName"/> <br/>
 *     年龄： <input name="age"/> <br/>
 *     生日： <input name="birth"/> <br/>
 *     宠物姓名：<input name="pet.name"/><br/>
 *     宠物年龄：<input name="pet.age"/>
 */
@Data
public class Person {
    
    private String userName;
    private Integer age;
    private Date birth;
    private Pet pet;
    
}

@Data
public class Pet {

    private String name;
    private String age;

}

@PostMapping("/saveuser")
public Person saveUser(Person person){
    return person;
}
```

#### 2、POJO封装过程

- **ServletModelAttributeMethodProcessor**

#### 3、参数处理原理

- HandlerMapping中找到能处理请求的Handler（Controller.method()）
- 为当前Handler 找一个适配器 HandlerAdapter； **RequestMappingHandlerAdapter**
- 适配器执行目标方法并确定方法参数的每一个值

##### 1、HandlerAdapter

![img](/assets/1603262942726-107353bd-f8b7-44f6-93cf-2a3cad4093cf.png)

0 - 支持方法上标注@RequestMapping 

1 - 支持函数式编程的

xxxxxx

##### 2、执行目标方法

```java
// Actually invoke the handler.
//DispatcherServlet -- doDispatch
mv = ha.handle(processedRequest, response, mappedHandler.getHandler());
mav = invokeHandlerMethod(request, response, handlerMethod); //执行目标方法


//ServletInvocableHandlerMethod
Object returnValue = invokeForRequest(webRequest, mavContainer, providedArgs);
//获取方法的参数值
Object[] args = getMethodArgumentValues(request, mavContainer, providedArgs);
```

##### 3、参数解析器-HandlerMethodArgumentResolver

确定将要执行的目标方法的每一个参数的值是什么;

SpringMVC目标方法能写多少种参数类型。取决于参数解析器。

![img](/assets/1603263283504-85bbd4d5-a9af-4dbf-b6a2-30b409868774.png)

![img](/assets/1603263394724-33122714-9d06-42ec-bf45-e440e8b49c05.png)

- 当前解析器是否支持解析这种参数
- 支持就调用 resolveArgument

##### 4、返回值处理器

![img](./assets/1603263524227-386da4be-43b1-4b17-a2cc-8cf886346af9.png)

##### 5、如何确定目标方法每一个参数的值

```java
============InvocableHandlerMethod==========================
protected Object[] getMethodArgumentValues(NativeWebRequest request, @Nullable ModelAndViewContainer mavContainer,
			Object... providedArgs) throws Exception {

		MethodParameter[] parameters = getMethodParameters();
		if (ObjectUtils.isEmpty(parameters)) {
			return EMPTY_ARGS;
		}

		Object[] args = new Object[parameters.length];
		for (int i = 0; i < parameters.length; i++) {
			MethodParameter parameter = parameters[i];
			parameter.initParameterNameDiscovery(this.parameterNameDiscoverer);
			args[i] = findProvidedArgument(parameter, providedArgs);
			if (args[i] != null) {
				continue;
			}
			if (!this.resolvers.supportsParameter(parameter)) {
				throw new IllegalStateException(formatArgumentError(parameter, "No suitable resolver"));
			}
			try {
				args[i] = this.resolvers.resolveArgument(parameter, mavContainer, request, this.dataBinderFactory);
			}
			catch (Exception ex) {
				// Leave stack trace for later, exception may actually be resolved and handled...
				if (logger.isDebugEnabled()) {
					String exMsg = ex.getMessage();
					if (exMsg != null && !exMsg.contains(parameter.getExecutable().toGenericString())) {
						logger.debug(formatArgumentError(parameter, exMsg));
					}
				}
				throw ex;
			}
		}
		return args;
	}
```

###### 5.1、挨个判断所有参数解析器那个支持解析这个参数

```java
@Nullable
private HandlerMethodArgumentResolver getArgumentResolver(MethodParameter parameter) {
    HandlerMethodArgumentResolver result = this.argumentResolverCache.get(parameter);
    if (result == null) {
        for (HandlerMethodArgumentResolver resolver : this.argumentResolvers) {
            if (resolver.supportsParameter(parameter)) {
                result = resolver;
                this.argumentResolverCache.put(parameter, result);
                break;
            }
        }
    }
    return result;
}
```

###### 5.2、解析这个参数的值

```java
调用各自 HandlerMethodArgumentResolver 的 resolveArgument 方法即可
```

###### 5.3、自定义类型参数 封装POJO

**ServletModelAttributeMethodProcessor  这个参数处理器支持**

 **是否为简单类型。**

```java
public static boolean isSimpleValueType(Class<?> type) {
		return (Void.class != type && void.class != type &&
				(ClassUtils.isPrimitiveOrWrapper(type) ||
				Enum.class.isAssignableFrom(type) ||
				CharSequence.class.isAssignableFrom(type) ||
				Number.class.isAssignableFrom(type) ||
				Date.class.isAssignableFrom(type) ||
				Temporal.class.isAssignableFrom(type) ||
				URI.class == type ||
				URL.class == type ||
				Locale.class == type ||
				Class.class == type));
	}
@Override
@Nullable
public final Object resolveArgument(MethodParameter parameter, @Nullable ModelAndViewContainer mavContainer,
        NativeWebRequest webRequest, @Nullable WebDataBinderFactory binderFactory) throws Exception {

    Assert.state(mavContainer != null, "ModelAttributeMethodProcessor requires ModelAndViewContainer");
    Assert.state(binderFactory != null, "ModelAttributeMethodProcessor requires WebDataBinderFactory");

    String name = ModelFactory.getNameForParameter(parameter);
    ModelAttribute ann = parameter.getParameterAnnotation(ModelAttribute.class);
    if (ann != null) {
        mavContainer.setBinding(name, ann.binding());
    }

    Object attribute = null;
    BindingResult bindingResult = null;

    if (mavContainer.containsAttribute(name)) {
        attribute = mavContainer.getModel().get(name);
    }
    else {
        // Create attribute instance
        try {
            attribute = createAttribute(name, parameter, binderFactory, webRequest);
        }
        catch (BindException ex) {
            if (isBindExceptionRequired(parameter)) {
                // No BindingResult parameter -> fail with BindException
                throw ex;
            }
            // Otherwise, expose null/empty value and associated BindingResult
            if (parameter.getParameterType() == Optional.class) {
                attribute = Optional.empty();
            }
            bindingResult = ex.getBindingResult();
        }
    }

    if (bindingResult == null) {
        // Bean property binding and validation;
        // skipped in case of binding failure on construction.
        WebDataBinder binder = binderFactory.createBinder(webRequest, attribute, name);
        if (binder.getTarget() != null) {
            if (!mavContainer.isBindingDisabled(name)) {
                bindRequestParameters(binder, webRequest);
            }
            validateIfApplicable(binder, parameter);
            if (binder.getBindingResult().hasErrors() && isBindExceptionRequired(binder, parameter)) {
                throw new BindException(binder.getBindingResult());
            }
        }
        // Value type adaptation, also covering java.util.Optional
        if (!parameter.getParameterType().isInstance(attribute)) {
            attribute = binder.convertIfNecessary(binder.getTarget(), parameter.getParameterType(), parameter);
        }
        bindingResult = binder.getBindingResult();
    }

    // Add resolved attribute and BindingResult at the end of the model
    Map<String, Object> bindingResultModel = bindingResult.getModel();
    mavContainer.removeAttributes(bindingResultModel);
    mavContainer.addAllAttributes(bindingResultModel);

    return attribute;
}
```

**WebDataBinder binder = binderFactory.createBinder(webRequest, attribute, name);**

**WebDataBinder :web数据绑定器，将请求参数的值绑定到指定的JavaBean里面**

**WebDataBinder 利用它里面的 Converters 将请求数据转成指定的数据类型。再次封装到JavaBean中**



**GenericConversionService：在设置每一个值的时候，找它里面的所有converter那个可以将这个数据类型（request带来参数的字符串）转换到指定的类型（JavaBean -- Integer）**

**byte -- > file**



@FunctionalInterface**public interface** Converter<S, T>

![img](./assets/1603337871521-25fc1aa1-133a-4ce0-a146-d565633d7658.png)

![img](E:/java学习/springboot/SpringBoot2/assets/1603338486441-9bbd22a9-813f-49bd-b51b-e66c7f4b8598.png)

未来我们可以给WebDataBinder里面放自己的Converter；

**private static final class** StringToNumber<T **extends** Number> **implements** Converter<String, T>



自定义 Converter

```java
    //1、WebMvcConfigurer定制化SpringMVC的功能
    @Bean
    public WebMvcConfigurer webMvcConfigurer(){
        return new WebMvcConfigurer() {
            @Override
            public void configurePathMatch(PathMatchConfigurer configurer) {
                UrlPathHelper urlPathHelper = new UrlPathHelper();
                // 不移除；后面的内容。矩阵变量功能就可以生效
                urlPathHelper.setRemoveSemicolonContent(false);
                configurer.setUrlPathHelper(urlPathHelper);
            }

            @Override
            public void addFormatters(FormatterRegistry registry) {
                registry.addConverter(new Converter<String, Pet>() {

                    @Override
                    public Pet convert(String source) {
                        // 啊猫,3
                        if(!StringUtils.isEmpty(source)){
                            Pet pet = new Pet();
                            String[] split = source.split(",");
                            pet.setName(split[0]);
                            pet.setAge(Integer.parseInt(split[1]));
                            return pet;
                        }
                        return null;
                    }
                });
            }
        };
    }
```

##### 6、目标方法执行完成

将所有的数据都放在 **ModelAndViewContainer**；包含要去的页面地址View。还包含Model数据。

![img](E:/java学习/springboot/SpringBoot2/assets/1603272018605-1bce3142-bdd9-4834-a028-c753e91c52ac.png)

##### 7、处理派发结果

**processDispatchResult**(processedRequest, response, mappedHandler, mv, dispatchException);



renderMergedOutputModel(mergedModel, getRequestToExpose(request), response);



```java
InternalResourceView：
@Override
	protected void renderMergedOutputModel(
			Map<String, Object> model, HttpServletRequest request, HttpServletResponse response) throws Exception {

		// Expose the model object as request attributes.
		exposeModelAsRequestAttributes(model, request);

		// Expose helpers as request attributes, if any.
		exposeHelpers(request);

		// Determine the path for the request dispatcher.
		String dispatcherPath = prepareForRendering(request, response);

		// Obtain a RequestDispatcher for the target resource (typically a JSP).
		RequestDispatcher rd = getRequestDispatcher(request, dispatcherPath);
		if (rd == null) {
			throw new ServletException("Could not get RequestDispatcher for [" + getUrl() +
					"]: Check that the corresponding file exists within your web application archive!");
		}

		// If already included or response already committed, perform include, else forward.
		if (useInclude(request, response)) {
			response.setContentType(getContentType());
			if (logger.isDebugEnabled()) {
				logger.debug("Including [" + getUrl() + "]");
			}
			rd.include(request, response);
		}

		else {
			// Note: The forwarded resource is supposed to determine the content type itself.
			if (logger.isDebugEnabled()) {
				logger.debug("Forwarding to [" + getUrl() + "]");
			}
			rd.forward(request, response);
		}
	}
```



```java
暴露模型作为请求域属性
// Expose the model object as request attributes.
		exposeModelAsRequestAttributes(model, request);
```



```java
protected void exposeModelAsRequestAttributes(Map<String, Object> model,
			HttpServletRequest request) throws Exception {

    //model中的所有数据遍历挨个放在请求域中
		model.forEach((name, value) -> {
			if (value != null) {
				request.setAttribute(name, value);
			}
			else {
				request.removeAttribute(name);
			}
		});
	}
```

### 4、数据响应与内容协商

![img](/assets/1606043749073-2573e24a-9ea9-459e-ad94-a433e1082624.png)

#### 1、响应JSON

##### 1.1、jackson.jar+@ResponseBody

```xml
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
web场景自动引入了json场景
    <dependency>
      <groupId>org.springframework.boot</groupId>
      <artifactId>spring-boot-starter-json</artifactId>
      <version>2.3.4.RELEASE</version>
      <scope>compile</scope>
    </dependency>
```

![img](E:/java学习/springboot/SpringBoot2/assets/1605151090728-f7c60e6f-d0c0-4541-bfa3-8cc805dfd5d6.png)

给前端自动返回json数据；

###### 1、返回值解析器

![img](/assets/1605151359370-01cd1fbe-628a-4eea-9430-d79a78f59125.png)

```java
try {
			this.returnValueHandlers.handleReturnValue(
					returnValue, getReturnValueType(returnValue), mavContainer, webRequest);
		}
	@Override
	public void handleReturnValue(@Nullable Object returnValue, MethodParameter returnType,
			ModelAndViewContainer mavContainer, NativeWebRequest webRequest) throws Exception {

		HandlerMethodReturnValueHandler handler = selectHandler(returnValue, returnType);
		if (handler == null) {
			throw new IllegalArgumentException("Unknown return value type: " + returnType.getParameterType().getName());
		}
		handler.handleReturnValue(returnValue, returnType, mavContainer, webRequest);
	}
RequestResponseBodyMethodProcessor  	
@Override
	public void handleReturnValue(@Nullable Object returnValue, MethodParameter returnType,
			ModelAndViewContainer mavContainer, NativeWebRequest webRequest)
			throws IOException, HttpMediaTypeNotAcceptableException, HttpMessageNotWritableException {

		mavContainer.setRequestHandled(true);
		ServletServerHttpRequest inputMessage = createInputMessage(webRequest);
		ServletServerHttpResponse outputMessage = createOutputMessage(webRequest);

		// Try even with null return value. ResponseBodyAdvice could get involved.
        // 使用消息转换器进行写出操作
		writeWithMessageConverters(returnValue, returnType, inputMessage, outputMessage);
	}
```

###### 2、返回值解析器原理

![img](E:/java学习/springboot/SpringBoot2/assets/1605151728659-68c8ce8a-1b2b-4ab0-b86d-c3a875184672.png)

- 1、返回值处理器判断是否支持这种类型返回值 supportsReturnType
- 2、返回值处理器调用 handleReturnValue 进行处理
- 3、RequestResponseBodyMethodProcessor 可以处理返回值标了@ResponseBody 注解的。
  - 1、利用 MessageConverters 进行处理 将数据写为json
    - 1、内容协商（浏览器默认会以请求头的方式告诉服务器他能接受什么样的内容类型）
    - 2、服务器最终根据自己自身的能力，决定服务器能生产出什么样内容类型的数据，
    - 3、SpringMVC会挨个遍历所有容器底层的 HttpMessageConverter ，看谁能处理？
      - 1、得到MappingJackson2HttpMessageConverter可以将对象写为json
      - 2、利用MappingJackson2HttpMessageConverter将对象转为json再写出去。


![img](/assets/1605163005521-a20d1d8e-0494-43d0-8135-308e7a22e896.png)

##### 1.2、SpringMVC到底支持哪些返回值

```java
ModelAndView
Model
View
ResponseEntity 
ResponseBodyEmitter
StreamingResponseBody
HttpEntity
HttpHeaders
Callable
DeferredResult
ListenableFuture
CompletionStage
WebAsyncTask
有 @ModelAttribute 且为对象类型的
@ResponseBody 注解 ---> RequestResponseBodyMethodProcessor；
```

##### 1.3、HTTPMessageConverter原理

###### 1、MessageConverter规范

![img](E:/java学习/springboot/SpringBoot2/assets/1605163447900-e2748217-0f31-4abb-9cce-546b4d790d0b.png)

HttpMessageConverter: 看是否支持将 此 Class类型的对象，转为MediaType类型的数据。

例子：Person对象转为JSON。或者 JSON转为Person

###### 2、默认的MessageConverter

![img](E:/java学习/springboot/SpringBoot2/assets/1605163584708-e19770d6-6b35-4caa-bf21-266b73cb1ef1.png)

0 - 只支持Byte类型的

1 - String

2 - String

3 - Resource

4 - ResourceRegion

5 - DOMSource.**class \ SAXSource.**class \ **StAXSource.**class \ **StreamSource.**class \ **Source.**class

**6 -** MultiValueMap

7 - **true** 

**8 - true**

**9 - 支持注解方式xml处理的。**



最终 MappingJackson2HttpMessageConverter  把对象转为JSON（利用底层的jackson的objectMapper转换的）

![img](E:/java学习/springboot/SpringBoot2/assets/1605164243168-1a31e9af-54a4-463e-b65a-c28ca7a8a2fa.png)

#### 2、内容协商

根据客户端接收能力不同，返回不同媒体类型的数据。

##### 1、引入xml依赖

```xml
<dependency>
    <groupId>com.fasterxml.jackson.dataformat</groupId>
    <artifactId>jackson-dataformat-xml</artifactId>
</dependency>
```

##### 2、postman分别测试返回json和xml

只需要改变请求头中Accept字段。Http协议中规定的，告诉服务器本客户端可以接收的数据类型。

![img](E:/java学习/springboot/SpringBoot2/assets/1605173127653-8a06cd0f-b8e1-4e22-9728-069b942eba3f.png)

##### 3、开启浏览器参数方式内容协商功能

为了方便内容协商，开启基于请求参数的内容协商功能。

```yaml
spring:
    contentnegotiation:
      favor-parameter: true  #开启请求参数内容协商模式
```

发请求： http://localhost:8080/test/person?format=json

[http://localhost:8080/test/person?format=xml](http://localhost:8080/test/person?format=json)

![img](E:/java学习/springboot/SpringBoot2/assets/1605230907471-b0ed34bc-6782-40e7-84b7-615726312f01.png)

确定客户端接收什么样的内容类型；

1、Parameter策略优先确定是要返回json数据（获取请求头中的format的值）

![img](E:/java学习/springboot/SpringBoot2/assets/1605231074299-25f5b062-2de1-4a09-91bf-11e018d6ec0e.png)

2、最终进行内容协商返回给客户端json即可。

##### 4、内容协商原理

- 1、判断当前响应头中是否已经有确定的媒体类型。MediaType
- **2、获取客户端（PostMan、浏览器）支持接收的内容类型。（获取客户端Accept请求头字段）【application/xml】**
  - **contentNegotiationManager 内容协商管理器 默认使用基于请求头的策略**
  - ![img](E:/java学习/springboot/SpringBoot2/assets/1605230462280-ef98de47-6717-4e27-b4ec-3eb0690b55d0.png)
  - **HeaderContentNegotiationStrategy  确定客户端可以接收的内容类型** 
  - ![img](E:/java学习/springboot/SpringBoot2/assets/1605230546376-65dcf657-7653-4a58-837a-f5657778201a.png)

- 3、遍历循环所有当前系统的 **MessageConverter**，看谁支持操作这个对象（Person）
- 4、找到支持操作Person的converter，把converter支持的媒体类型统计出来。
- 5、客户端需要【application/xml】。服务端能力【10种、json、xml】
- ![img](E:/java学习/springboot/SpringBoot2/assets/1605173876646-f63575e2-50c8-44d5-9603-c2d11a78adae.png)
- 6、进行内容协商的最佳匹配媒体类型
- 7、用 支持 将对象转为 最佳匹配媒体类型 的converter。调用它进行转化 。

![img](E:/java学习/springboot/SpringBoot2/assets/1605173657818-73331882-6086-490c-973b-af46ccf07b32.png)

导入了jackson处理xml的包，xml的converter就会自动进来

```java
WebMvcConfigurationSupport
jackson2XmlPresent = ClassUtils.isPresent("com.fasterxml.jackson.dataformat.xml.XmlMapper", classLoader);

if (jackson2XmlPresent) {
    Jackson2ObjectMapperBuilder builder = Jackson2ObjectMapperBuilder.xml();
    if (this.applicationContext != null) {
        builder.applicationContext(this.applicationContext);
    }
    messageConverters.add(new MappingJackson2XmlHttpMessageConverter(builder.build()));
}
```

##### 5、自定义 MessageConverter

**实现多协议数据兼容。json、xml、x-guigu**

0、**@ResponseBody 响应数据出去 调用 RequestResponseBodyMethodProcessor** 处理

1、Processor 处理方法返回值。通过 **MessageConverter** 处理

2、所有 **MessageConverter** 合起来可以支持各种媒体类型数据的操作（读、写）

3、内容协商找到最终的 **messageConverter**；



SpringMVC的什么功能。一个入口给容器中添加一个  WebMvcConfigurer

```java
@Bean
public WebMvcConfigurer webMvcConfigurer(){
	return new WebMvcConfigurer() {

        @Override
        public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {

        }
	}
}
```

![img](E:/java学习/springboot/SpringBoot2/assets/1605260623995-8b1f7cec-9713-4f94-9cf1-8dbc496bd245.png)



![img](E:/java学习/springboot/SpringBoot2/assets/1605261062877-0a27cc41-51cb-4018-a9af-4e0338a247cd.png)

**有可能我们添加的自定义的功能会覆盖默认很多功能，导致一些默认的功能失效。**

**大家考虑，上述功能除了我们完全自定义外？SpringBoot有没有为我们提供基于配置文件的快速修改媒体类型功能？怎么配置呢？【提示：参照SpringBoot官方文档web开发内容协商章节】**



### 5、视图解析与模板引擎

视图解析：**SpringBoot默认不支持 JSP，需要引入第三方模板引擎技术实现页面渲染。**

#### 1、视图解析

![img](E:/java学习/springboot/SpringBoot2/assets/1606043749039-cefbf687-4feb-441d-bad8-c6d933248d3c.png)

##### 1、视图解析原理流程

1、目标方法处理的过程中，所有数据都会被放在 **ModelAndViewContainer 里面。包括数据和视图地址**

**2、方法的参数是一个自定义类型对象（从请求参数中确定的），把他重新放在** **ModelAndViewContainer** 

**3、任何目标方法执行完成以后都会返回 ModelAndView（****数据和视图地址****）。**

**4、****processDispatchResult  处理派发结果（页面该如何响应）**

- 1、**render**(**mv**, request, response); 进行页面渲染逻辑
  - 1、根据方法的String返回值得到 **View** 对象【定义了页面的渲染逻辑】
    - 1、所有的视图解析器尝试是否能根据当前返回值得到**View**对象
    - 2、得到了  **redirect:/main.html** --> Thymeleaf new **RedirectView**()
    - 3、ContentNegotiationViewResolver 里面包含了下面所有的视图解析器，内部还是利用下面所有视图解析器得到视图对象。
    - 4、view.render(mv.getModelInternal(), request, response);   视图对象调用自定义的render进行页面渲染工作

  - **RedirectView 如何渲染【重定向到一个页面】**
    - **1、获取目标url地址**
    - **2、** **response.sendRedirect(encodedURL);**

**视图解析：**

- **返回值以 forward: 开始： new InternalResourceView(forwardUrl); -->  转发  request.getRequestDispatcher(path).forward(request, response);** 
- **返回值以** **redirect: 开始：** **new RedirectView() --》 render就是重定向** 
- **返回值是普通字符串： new ThymeleafView（）--->** 



自定义视图解析器+自定义视图； **大厂学院。**

![img](E:/java学习/springboot/SpringBoot2/assets/1605680247945-088b0f17-185c-490b-8889-103e8b4d8c07.png)

![img](E:/java学习/springboot/SpringBoot2/assets/1605679959020-54b96fe7-f2fc-4b4d-a392-426e1d5413de.png)



![img](E:/java学习/springboot/SpringBoot2/assets/1605679471537-7db702dc-b165-4dc6-b64a-26459ee5fd6c.png)



![img](E:/java学习/springboot/SpringBoot2/assets/1605679913592-151a616a-c754-4da3-a2c1-91dc0230a48d.png)

#### 2、模板引擎-Thymeleaf

##### 1、thymeleaf简介

Thymeleaf is a modern server-side Java template engine for both web and standalone environments, capable of processing HTML, XML, JavaScript, CSS and even plain text.

**现代化、服务端Java模板引擎**

##### 2、基本语法

###### 1、表达式

| 表达式名字 | 语法   | 用途                               |
| ---------- | ------ | ---------------------------------- |
| 变量取值   | ${...} | 获取请求域、session域、对象等值    |
| 选择变量   | *{...} | 获取上下文对象值                   |
| 消息       | #{...} | 获取国际化等值                     |
| 链接       | @{...} | 生成链接                           |
| 片段表达式 | ~{...} | jsp:include 作用，引入公共页面片段 |



###### 2、字面量

文本值: **'one text'** **,** **'Another one!'** **,…**数字: **0** **,** **34** **,** **3.0** **,** **12.3** **,…**布尔值: **true** **,** **false**

空值: **null**

变量： one，two，.... 变量不能有空格

###### 3、文本操作

字符串拼接: **+**

变量替换: **|The name is ${name}|** 

###### 4、数学运算

运算符: + , - , * , / , %

###### 5、布尔运算

运算符:  **and** **,** **or**

一元运算: **!** **,** **not** 

###### 6、比较运算

比较: **>** **,** **<** **,** **>=** **,** **<=** **(** **gt** **,** **lt** **,** **ge** **,** **le** **)**等式: **==** **,** **!=** **(** **eq** **,** **ne** **)** 

###### 7、条件运算

If-then: **(if) ? (then)**

If-then-else: **(if) ? (then) : (else)**

Default: (value) **?: (defaultvalue)** 

###### 8、特殊操作

无操作： _

##### 3、设置属性值-th:attr

设置单个值

```html
<form action="subscribe.html" th:attr="action=@{/subscribe}">
  <fieldset>
    <input type="text" name="email" />
    <input type="submit" value="Subscribe!" th:attr="value=#{subscribe.submit}"/>
  </fieldset>
</form>
```

设置多个值

```html
<img src="../../images/gtvglogo.png"  th:attr="src=@{/images/gtvglogo.png},title=#{logo},alt=#{logo}" />
```



以上两个的代替写法 th:xxxx

```html
<input type="submit" value="Subscribe!" th:value="#{subscribe.submit}"/>
<form action="subscribe.html" th:action="@{/subscribe}">
```



所有h5兼容的标签写法

https://www.thymeleaf.org/doc/tutorials/3.0/usingthymeleaf.html#setting-value-to-specific-attributes



##### 4、迭代

```html
<tr th:each="prod : ${prods}">
        <td th:text="${prod.name}">Onions</td>
        <td th:text="${prod.price}">2.41</td>
        <td th:text="${prod.inStock}? #{true} : #{false}">yes</td>
</tr>
```



```html
<tr th:each="prod,iterStat : ${prods}" th:class="${iterStat.odd}? 'odd'">
  <td th:text="${prod.name}">Onions</td>
  <td th:text="${prod.price}">2.41</td>
  <td th:text="${prod.inStock}? #{true} : #{false}">yes</td>
</tr>
```



##### 5、条件运算

```html
<a href="comments.html"
th:href="@{/product/comments(prodId=${prod.id})}"
th:if="${not #lists.isEmpty(prod.comments)}">view</a>
```



```html
<div th:switch="${user.role}">
  <p th:case="'admin'">User is an administrator</p>
  <p th:case="#{roles.manager}">User is a manager</p>
  <p th:case="*">User is some other thing</p>
</div>
```



##### 6、属性优先级

![img](E:/java学习/springboot/SpringBoot2/assets/1605498132699-4fae6085-a207-456c-89fa-e571ff1663da.png)



#### 3、thymeleaf使用

##### 1、引入Starter

```java
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-thymeleaf</artifactId>
        </dependency>
```

##### 2、自动配置好了thymeleaf

```java
@Configuration(proxyBeanMethods = false)
@EnableConfigurationProperties(ThymeleafProperties.class)
@ConditionalOnClass({ TemplateMode.class, SpringTemplateEngine.class })
@AutoConfigureAfter({ WebMvcAutoConfiguration.class, WebFluxAutoConfiguration.class })
public class ThymeleafAutoConfiguration { }
```



自动配好的策略

- 1、所有thymeleaf的配置值都在 ThymeleafProperties
- 2、配置好了 **SpringTemplateEngine** 
- **3、配好了** **ThymeleafViewResolver** 
- 4、我们只需要直接开发页面

```java
	public static final String DEFAULT_PREFIX = "classpath:/templates/";

	public static final String DEFAULT_SUFFIX = ".html";  //xxx.html
```

##### 3、页面开发

```java
package com.pzb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

/**
 * @Description TODO 配合 @Controller + thymeleaf 插件，实现静态页面的跳转，通过Model ，将数据封装到请求体中，实现后端传数据到前端
 * @Author zbpeng
 * @DATE 2024/9/13 10:41
 */
@Controller
public class ViewTestController {
    @GetMapping("/pzb")
    public String haha(Model model){
        model.addAttribute("msg", "你好 MrSponge!");
        return "haha";
    }
}

```



haha.html

```java
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
</head>
<body>
<!-- html语言：通过th实现动态更新值，查看页面时`哈哈😄` 时没有的
        thymeleaf语法：通过`${key}` 获取请求体中的value
-->
<h1 th:text="${msg}">哈哈😄</h1>
</body>
</html>
```

#### 4、构建后台管理系统

##### 1、项目创建

thymeleaf、web-starter、devtools、lombok

##### 2、静态资源处理

自动配置好，我们只需要把所有静态资源放到 static 文件夹下

##### 3、路径构建

th:action="@{/login}"

##### 4、模板抽取

th:insert/replace/include

##### 5、页面跳转

```java
    @PostMapping("/login")
    public String main(User user, HttpSession session, Model model){

        if(StringUtils.hasLength(user.getUserName()) && "123456".equals(user.getPassword())){
            //把登陆成功的用户保存起来
            session.setAttribute("loginUser",user);
            //登录成功重定向到main.html;  重定向防止表单重复提交
            return "redirect:/main.html";
        }else {
            model.addAttribute("msg","账号密码错误");
            //回到登录页面
            return "login";
        }

    }
```

##### 6、数据渲染

```java
    @GetMapping("/dynamic_table")
    public String dynamic_table(Model model){
        //表格内容的遍历
        List<User> users = Arrays.asList(new User("zhangsan", "123456"),
                new User("lisi", "123444"),
                new User("haha", "aaaaa"),
                new User("hehe ", "aaddd"));
        model.addAttribute("users",users);

        return "table/dynamic_table";
    }
        <table class="display table table-bordered" id="hidden-table-info">
        <thead>
        <tr>
            <th>#</th>
            <th>用户名</th>
            <th>密码</th>
        </tr>
        </thead>
        <tbody>
        <tr class="gradeX" th:each="user,stats:${users}">
            <td th:text="${stats.count}">Trident</td>
            <td th:text="${user.userName}">Internet</td>
            <td >[[${user.password}]]</td>
        </tr>
        </tbody>
        </table>
```



#### 6、拦截器

##### 1、HandlerInterceptor 接口

```java
/**
 * 登录检查
 * 1、配置好拦截器要拦截哪些请求
 * 2、把这些配置放在容器中
 */
@Slf4j
public class LoginInterceptor implements HandlerInterceptor {

    /**
     * 目标方法执行之前
     * @param request
     * @param response
     * @param handler
     * @return
     * @throws Exception
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        String requestURI = request.getRequestURI();
        log.info("preHandle拦截的请求路径是{}",requestURI);

        //登录检查逻辑
        HttpSession session = request.getSession();

        Object loginUser = session.getAttribute("loginUser");

        if(loginUser != null){
            //放行
            return true;
        }

        //拦截住。未登录。跳转到登录页
        request.setAttribute("msg","请先登录");
//        re.sendRedirect("/");
        request.getRequestDispatcher("/").forward(request,response);
        return false;
    }

    /**
     * 目标方法执行完成以后
     * @param request
     * @param response
     * @param handler
     * @param modelAndView
     * @throws Exception
     */
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        log.info("postHandle执行{}",modelAndView);
    }

    /**
     * 页面渲染以后
     * @param request
     * @param response
     * @param handler
     * @param ex
     * @throws Exception
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        log.info("afterCompletion执行异常{}",ex);
    }
}
```



##### 2、配置拦截器

```java
/**
 * 1、编写一个拦截器实现HandlerInterceptor接口
 * 2、拦截器注册到容器中（实现WebMvcConfigurer的addInterceptors）
 * 3、指定拦截规则【如果是拦截所有，静态资源也会被拦截】
 */
@Configuration
public class AdminWebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/**")  //所有请求都被拦截包括静态资源
                .excludePathPatterns("/","/login","/css/**","/fonts/**","/images/**","/js/**"); //放行的请求
    }
}
```



##### 3、拦截器原理

1、根据当前请求，找到**HandlerExecutionChain【**可以处理请求的handler以及handler的所有 拦截器】

2、先来**顺序执行** 所有拦截器的 preHandle方法

- 1、如果当前拦截器prehandler返回为true。则执行下一个拦截器的preHandle
- 2、如果当前拦截器返回为false。直接    倒序执行所有已经执行了的拦截器的  afterCompletion；

**3、如果任何一个拦截器返回false。直接跳出不执行目标方法**

**4、所有拦截器都返回True。执行目标方法**

**5、倒序执行所有拦截器的postHandle方法。**

**6、前面的步骤有任何异常都会直接倒序触发** afterCompletion

7、页面成功渲染完成以后，也会倒序触发 afterCompletion



![img](E:/java学习/springboot/SpringBoot2/assets/1605764129365-5b31a748-1541-4bee-9692-1917b3364bc6.png)



![img](E:/java学习/springboot/SpringBoot2/assets/1605765121071-64cfc649-4892-49a3-ac08-88b52fb4286f.png)

#### 7、文件上传

##### 1、页面表单

```html
<form method="post" action="/upload" enctype="multipart/form-data">
    <input type="file" name="file"><br>
    <input type="submit" value="提交">
</form>
```

##### 2、文件上传代码

```java
    /**
     * MultipartFile 自动封装上传过来的文件
     * @param email
     * @param username
     * @param headerImg
     * @param photos
     * @return
     */
    @PostMapping("/upload")
    public String upload(@RequestParam("email") String email,
                         @RequestParam("username") String username,
                         @RequestPart("headerImg") MultipartFile headerImg,
                         @RequestPart("photos") MultipartFile[] photos) throws IOException {

        log.info("上传的信息：email={}，username={}，headerImg={}，photos={}",
                email,username,headerImg.getSize(),photos.length);

        if(!headerImg.isEmpty()){
            //保存到文件服务器，OSS服务器
            String originalFilename = headerImg.getOriginalFilename();
            headerImg.transferTo(new File("H:\\cache\\"+originalFilename));
        }

        if(photos.length > 0){
            for (MultipartFile photo : photos) {
                if(!photo.isEmpty()){
                    String originalFilename = photo.getOriginalFilename();
                    photo.transferTo(new File("H:\\cache\\"+originalFilename));
                }
            }
        }


        return "main";
    }
```

在传文件的过程中，可能会遇到如下报错：

```txt
Servlet.service() for servlet [dispatcherServlet] in context with path [] threw exception [Request processing failed; nested exception is org.springframework.web.multipart.MaxUploadSizeExceededException: Maximum upload size exceeded; nested exception is java.lang.IllegalStateException: org.apache.tomcat.util.http.fileupload.impl.FileSizeLimitExceededException: The field photos exceeds its maximum permitted size of 1048576 bytes.] with root cause
```

​	这是上传的文件大小超出了默认设置上传文件大小引起的。了安全起见，默认设置了文件上传的大小限制。这是为了防止恶意用户通过上传非常大的文件来耗尽服务器资源或进行拒绝服务（DoS）攻击。当你尝试上传的文件大小超过了这些限制时，服务器就会抛出异常 `MaxUploadSizeExceededException`。

只需修改默认配置的值即可：

```yaml
 spring:
  servlet:
    multipart:
      max-file-size: 10MB # max-file-size: 这个属性设置了单个文件上传的最大大小。默认1M
      max-request-size: 50MB # max-request-size: 这个属性设置了整个请求（包括所有文件和表单数据）的最大大小。在这个例子中，它被设置为50MB。这是为了防止单个请求过大而耗尽服务器资源。默认10M
```

> 服务器处理这些文件，需要消耗资源，因合理配置上传文件大小，即是对服务器资源的考虑，也是对安全方面的考虑

##### 3、自动配置原理

**文件上传自动配置类-MultipartAutoConfiguration-****MultipartProperties**

- 自动配置好了 **StandardServletMultipartResolver   【文件上传解析器】**
- **原理步骤**

- - **1、请求进来使用文件上传解析器判断（**isMultipart**）并封装（**resolveMultipart，**返回**MultipartHttpServletRequest**）文件上传请求**
  - **2、参数解析器来解析请求中的文件内容封装成MultipartFile**
  - **3、将request中文件信息封装为一个Map；**MultiValueMap<String, MultipartFile>

**FileCopyUtils**。实现文件流的拷贝

```java
    @PostMapping("/upload")
    public String upload(@RequestParam("email") String email,
                         @RequestParam("username") String username,
                         @RequestPart("headerImg") MultipartFile headerImg,
                         @RequestPart("photos") MultipartFile[] photos)
```

![img](E:/java学习/springboot/SpringBoot2/assets/1605847414866-32b6cc9c-5191-4052-92eb-069d652dfbf9.png)

#### 8、异常处理

##### 1、错误处理

###### 1、默认规则

- 默认情况下，Spring Boot提供`/error`处理所有错误的映射
- 对于机器客户端，它将生成JSON响应，其中包含错误，HTTP状态和异常消息的详细信息。对于浏览器客户端，响应一个“ whitelabel”错误视图，以HTML格式呈现相同的数据
- ![img](E:/java学习/springboot/SpringBoot2/assets/1606024421363-77083c34-0b0e-4698-bb72-42da351d3944.png)![img](E:/java学习/springboot/SpringBoot2/assets/1606024616835-bc491bf0-c3b1-4ac3-b886-d4ff3c9874ce.png)
- **要对其进行自定义，添加**`**View**`**解析为**`**error**``**
  **`
- 要完全替换默认行为，可以实现 `ErrorController `并注册该类型的Bean定义，或添加`ErrorAttributes类型的组件`以使用现有机制但替换其内容。
- error/下的4xx，5xx页面会被自动解析；
  - ![img](E:/java学习/springboot/SpringBoot2/assets/1606024592756-d4ab8a6b-ec37-426b-8b39-010463603d57.png)


###### 2、定制错误处理逻辑

- 自定义错误页
  - error/404.html   error/5xx.html；有精确的错误状态码页面就匹配精确，没有就找 4xx.html；如果都没有就触发白页

- @ControllerAdvice+@ExceptionHandler处理全局异常；底层是 **ExceptionHandlerExceptionResolver 支持的**
- @ResponseStatus+自定义异常 ；底层是 **ResponseStatusExceptionResolver ，把responsestatus注解的信息底层调用response.sendError(statusCode, resolvedReason)；tomcat发送的/error**
- Spring底层的异常，如 参数类型转换异常；**DefaultHandlerExceptionResolver 处理框架底层的异常。**
  - response.sendError(HttpServletResponse.**SC_BAD_REQUEST**, ex.getMessage()); 
  - ![img](E:/java学习/springboot/SpringBoot2/assets/1606114118010-f4aaf5ee-2747-4402-bc82-08321b2490ed.png)

- 自定义实现 HandlerExceptionResolver 处理异常；可以作为默认的全局异常处理规则
  - ![img](E:/java学习/springboot/SpringBoot2/assets/1606114688649-e6502134-88b3-48db-a463-04c23eddedc7.png)

- **ErrorViewResolver**  实现自定义处理异常；
  - response.sendError 。error请求就会转给controller
  - 你的异常没有任何人能处理。tomcat底层 response.sendError。error请求就会转给controller
  - **basicErrorController 要去的页面地址是** **ErrorViewResolver**  ；


###### 3、异常处理自动配置原理

- **ErrorMvcAutoConfiguration  自动配置异常处理规则**
  - **容器中的组件：类型：DefaultErrorAttributes ->** **id：errorAttributes**
    - **public class DefaultErrorAttributes  implements ErrorAttributes , HandlerExceptionResolver**
    - **DefaultErrorAttributes**：定义错误页面中可以包含哪些数据。
    - ![img](E:/java学习/springboot/SpringBoot2/assets/1606044430037-8d599e30-1679-407c-96b7-4df345848fa4.png)
    - ![img](E:/java学习/springboot/SpringBoot2/assets/1606044487738-8cb1dcda-08c5-4104-a634-b2468512e60f.png)

  - **容器中的组件：类型：** **BasicErrorController --> id：basicErrorController（json+白页 适配响应）**
    - **处理默认** **/error 路径的请求；页面响应** **new** ModelAndView(**"error"**, model)；
    - **容器中有组件 View**->**id是error**；（响应默认错误页）
    - 容器中放组件 **BeanNameViewResolver（视图解析器）；按照返回的视图名作为组件的id去容器中找View对象。**

  - **容器中的组件：**类型：**DefaultErrorViewResolver -> id：conventionErrorViewResolver**
    - 如果发生错误，会以HTTP的状态码 作为视图页地址（viewName），找到真正的页面
    - error/404、5xx.html


如果想要返回页面；就会找error视图【**StaticView**】。(默认是一个白页)

![img](E:/java学习/springboot/SpringBoot2/assets/1606043870164-3770e116-344f-448e-8bff-8f32438edc9a.png)写出去json

![img](E:/java学习/springboot/SpringBoot2/assets/1606043904074-50b7f088-2d2b-4da5-85e2-0a756da74dca.png) 错误页

###### 4、异常处理步骤流程

1、执行目标方法，目标方法运行期间有任何异常都会被catch、而且标志当前请求结束；并且用 **dispatchException** 

2、进入视图解析流程（页面渲染？） 

processDispatchResult(processedRequest, response, mappedHandler, **mv**, **dispatchException**);

3、**mv** = **processHandlerException**；处理handler发生的异常，处理完成返回ModelAndView；

- 1、遍历所有的 **handlerExceptionResolvers，看谁能处理当前异常【HandlerExceptionResolver处理器异常解析器】**
  - ![img](E:/java学习/springboot/SpringBoot2/assets/1606047252166-ce71c3a1-0e0e-4499-90f4-6d80014ca19f.png)

- **2、系统默认的  异常解析器；**
  - ![img](E:/java学习/springboot/SpringBoot2/assets/1606047109161-c68a46c1-202a-4db1-bbeb-23fcae49bbe9.png)
  - **1、DefaultErrorAttributes先来处理异常。把异常信息保存到rrequest域，并且返回null；**
  - **2、默认没有任何人能处理异常，所以异常会被抛出**
    - **1、如果没有任何人能处理最终底层就会发送 /error 请求。会被底层的BasicErrorController处理**
    - **2、解析错误视图；遍历所有的    ErrorViewResolver  看谁能解析。**
    - ![img](E:/java学习/springboot/SpringBoot2/assets/1606047900473-e31c1dc3-7a5f-4f70-97de-5203429781fa.png)
    - **3、默认的** **DefaultErrorViewResolver ,作用是把响应状态码作为错误页的地址，error/500.html** 
    - **4、模板引擎最终响应这个页面** **error/500.html** 


#### 9、Web原生组件注入（Servlet、Filter、Listener）

##### 1、使用Servlet API

@ServletComponentScan(basePackages = **"com.lsx.admin"**) :指定原生Servlet组件都放在那里

@WebServlet(urlPatterns = **"/my"**)：效果：直接响应，**没有经过Spring的拦截器？**

@WebFilter(urlPatterns={**"/css/\*"**,**"/images/\*"**})

@WebListener

推荐可以使用以上这种方式；



扩展：DispatchServlet 如何注册进来

- 容器中自动配置了  DispatcherServlet  属性绑定到 WebMvcProperties；对应的配置文件配置项是 **spring.mvc。**
- **通过** **ServletRegistrationBean**<DispatcherServlet> 把 DispatcherServlet  配置进来。
- 默认映射的是 / 路径。

![img](E:/java学习/springboot/SpringBoot2/assets/1606284869220-8b63d54b-39c4-40f6-b226-f5f095ef9304.png)

Tomcat-Servlet；

多个Servlet都能处理到同一层路径，精确优选原则

A： /my/

B： /my/1

##### 2、使用RegistrationBean

```java
ServletRegistrationBean`, `FilterRegistrationBean`, and `ServletListenerRegistrationBean
@Configuration
public class MyRegistConfig {

    @Bean
    public ServletRegistrationBean myServlet(){
        MyServlet myServlet = new MyServlet();

        return new ServletRegistrationBean(myServlet,"/my","/my02");
    }


    @Bean
    public FilterRegistrationBean myFilter(){

        MyFilter myFilter = new MyFilter();
//        return new FilterRegistrationBean(myFilter,myServlet());
        FilterRegistrationBean filterRegistrationBean = new FilterRegistrationBean(myFilter);
        filterRegistrationBean.setUrlPatterns(Arrays.asList("/my","/css/*"));
        return filterRegistrationBean;
    }

    @Bean
    public ServletListenerRegistrationBean myListener(){
        MySwervletContextListener mySwervletContextListener = new MySwervletContextListener();
        return new ServletListenerRegistrationBean(mySwervletContextListener);
    }
}
```

#### 10、嵌入式Servlet容器

##### 1、切换嵌入式Servlet容器

- 默认支持的webServer

- - `Tomcat`, `Jetty`, or `Undertow`
  - `ServletWebServerApplicationContext 容器启动寻找ServletWebServerFactory 并引导创建服务器`

- 切换服务器

![img](E:/java学习/springboot/SpringBoot2/assets/1606280937533-504d0889-b893-4a01-af68-2fc31ffce9fc.png)

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
    <exclusions>
        <exclusion>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-tomcat</artifactId>
        </exclusion>
    </exclusions>
</dependency>
```

- 原理
  - SpringBoot应用启动发现当前是Web应用。web场景包-导入tomcat
  - web应用会创建一个web版的ioc容器 `ServletWebServerApplicationContext` 
  - `ServletWebServerApplicationContext` 启动的时候寻找 `**ServletWebServerFactory**``（Servlet 的web服务器工厂---> Servlet 的web服务器）` 
  - SpringBoot底层默认有很多的WebServer工厂；`TomcatServletWebServerFactory`, `JettyServletWebServerFactory`, or `UndertowServletWebServerFactory`
  - `底层直接会有一个自动配置类。ServletWebServerFactoryAutoConfiguration`
  - `ServletWebServerFactoryAutoConfiguration导入了ServletWebServerFactoryConfiguration（配置类）`
  - `ServletWebServerFactoryConfiguration 配置类 根据动态判断系统中到底导入了那个Web服务器的包。（默认是web-starter导入tomcat包），容器中就有 TomcatServletWebServerFactory`
  - `TomcatServletWebServerFactory 创建出Tomcat服务器并启动；TomcatWebServer 的构造器拥有初始化方法initialize---this.tomcat.start();`
  - `内嵌服务器，就是手动把启动服务器的代码调用（tomcat核心jar包存在）`

- ``

##### 2、定制Servlet容器

- 实现  **WebServerFactoryCustomizer**<ConfigurableServletWebServerFactory> 
  - 把配置文件的值和`**ServletWebServerFactory 进行绑定**`

- 修改配置文件 **server.xxx**
- 直接自定义 **ConfigurableServletWebServerFactory** 

**xxxxxCustomizer**：定制化器，可以改变xxxx的默认规则

```java
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.boot.web.servlet.server.ConfigurableServletWebServerFactory;
import org.springframework.stereotype.Component;

@Component
public class CustomizationBean implements WebServerFactoryCustomizer<ConfigurableServletWebServerFactory> {

    @Override
    public void customize(ConfigurableServletWebServerFactory server) {
        server.setPort(9000);
    }

}
```

#### 11、定制化原理

##### 1、定制化的常见方式 

- 修改配置文件；
- **xxxxxCustomizer；**
- **编写自定义的配置类   xxxConfiguration；+** **@Bean替换、增加容器中默认组件；视图解析器** 
- **Web应用 编写一个配置类实现** **WebMvcConfigurer 即可定制化web功能；+ @Bean给容器中再扩展一些组件**

```java
@Configuration
public class AdminWebConfig implements WebMvcConfigurer
```

- @EnableWebMvc + WebMvcConfigurer —— @Bean  可以全面接管SpringMVC，所有规则全部自己重新配置； 实现定制和扩展功能

  - 原理
  - 1、WebMvcAutoConfiguration  默认的SpringMVC的自动配置功能类。静态资源、欢迎页.....
  - 2、一旦使用 @EnableWebMvc 、会 @Import(DelegatingWebMvcConfiguration.**class**)
  - 3、**DelegatingWebMvcConfiguration** 的 作用，只保证SpringMVC最基本的使用
    - 把所有系统中的 WebMvcConfigurer 拿过来。所有功能的定制都是这些 WebMvcConfigurer  合起来一起生效
    - 自动配置了一些非常底层的组件。**RequestMappingHandlerMapping**、这些组件依赖的组件都是从容器中获取
    - **public class** DelegatingWebMvcConfiguration **extends WebMvcConfigurationSupport**

  - 4、**WebMvcAutoConfiguration** 里面的配置要能生效 必须  @ConditionalOnMissingBean(**WebMvcConfigurationSupport**.**class**)
  - 5、@EnableWebMvc  导致了 **WebMvcAutoConfiguration  没有生效。**

- ... ...

##### 2、原理分析套路

**场景starter** **- xxxxAutoConfiguration - 导入xxx组件 - 绑定xxxProperties --** **绑定配置文件项** 

## 03、数据访问

### 1、SQL

#### 1、数据源的自动配置-**HikariDataSource**

##### 1、导入JDBC场景

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jdbc</artifactId>
</dependency>
```

![img](E:/java学习/springboot/SpringBoot2/assets/1606366100317-5e0199fa-6709-4d32-bce3-bb262e2e5e6a.png)

数据库驱动？

为什么导入JDBC场景，官方不导入驱动？官方不知道我们接下要操作什么数据库。

数据库版本和驱动版本对应

```xml
默认版本：<mysql.version>8.0.22</mysql.version>

        <dependency>
            <groupId>mysql</groupId>
            <artifactId>mysql-connector-java</artifactId>
<!--            <version>5.1.49</version>-->
        </dependency>
想要修改版本
1、直接依赖引入具体版本（maven的就近依赖原则）
2、重新声明版本（maven的属性的就近优先原则）
    <properties>
        <java.version>1.8</java.version>
        <mysql.version>5.1.49</mysql.version>
    </properties>
```

##### 2、分析自动配置

###### 1、自动配置的类

- DataSourceAutoConfiguration ： 数据源的自动配置
  - 修改数据源相关的配置：**spring.datasource**
  - **数据库连接池的配置，是自己容器中没有DataSource才自动配置的**
  - 底层配置好的连接池是：**HikariDataSource**


```java
	@Configuration(proxyBeanMethods = false)
	@Conditional(PooledDataSourceCondition.class)
	@ConditionalOnMissingBean({ DataSource.class, XADataSource.class })
	@Import({ DataSourceConfiguration.Hikari.class, DataSourceConfiguration.Tomcat.class,
			DataSourceConfiguration.Dbcp2.class, DataSourceConfiguration.OracleUcp.class,
			DataSourceConfiguration.Generic.class, DataSourceJmxConfiguration.class })
	protected static class PooledDataSourceConfiguration
```

- DataSourceTransactionManagerAutoConfiguration： 事务管理器的自动配置
- JdbcTemplateAutoConfiguration： **JdbcTemplate的自动配置，可以来对数据库进行crud**
  - 可以修改这个配置项@ConfigurationProperties(prefix = **"spring.jdbc"**) 来修改JdbcTemplate
  - `@Bean @Primary`    JdbcTemplate；容器中有这个组件

- JndiDataSourceAutoConfiguration： jndi的自动配置
- XADataSourceAutoConfiguration： 分布式事务相关的

##### 3、修改配置项

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/db_account
    username: root
    password: 123456
    driver-class-name: com.mysql.jdbc.Driver
```

##### 4、测试

```java
@Slf4j
@SpringBootTest
class Boot05WebAdminApplicationTests {

    @Autowired
    JdbcTemplate jdbcTemplate;


    @Test
    void contextLoads() {

//        jdbcTemplate.queryForObject("select * from account_tbl")
//        jdbcTemplate.queryForList("select * from account_tbl",)
        Long aLong = jdbcTemplate.queryForObject("select count(*) from account_tbl", Long.class);
        log.info("记录总数：{}",aLong);
    }

}
```

#### 2、使用Druid数据源

##### 1、druid官方github地址

https://github.com/alibaba/druid

整合第三方技术的两种方式

- 自定义
- 找starter

##### 2、自定义方式

###### 1、创建数据源

```xml
<dependency>
    <groupId>com.alibaba</groupId>
    <artifactId>druid</artifactId>
    <version>1.1.17</version>
</dependency>

<bean id="dataSource" class="com.alibaba.druid.pool.DruidDataSource"
		destroy-method="close">
		<property name="url" value="${jdbc.url}" />
		<property name="username" value="${jdbc.username}" />
		<property name="password" value="${jdbc.password}" />
		<property name="maxActive" value="20" />
		<property name="initialSize" value="1" />
		<property name="maxWait" value="60000" />
		<property name="minIdle" value="1" />
		<property name="timeBetweenEvictionRunsMillis" value="60000" />
		<property name="minEvictableIdleTimeMillis" value="300000" />
		<property name="testWhileIdle" value="true" />
		<property name="testOnBorrow" value="false" />
		<property name="testOnReturn" value="false" />
		<property name="poolPreparedStatements" value="true" />
		<property name="maxOpenPreparedStatements" value="20" />
```

###### 2、StatViewServlet

StatViewServlet的用途包括：

- 提供监控信息展示的html页面
- 提供监控信息的JSON API

```xml
	<servlet>
		<servlet-name>DruidStatView</servlet-name>
		<servlet-class>com.alibaba.druid.support.http.StatViewServlet</servlet-class>
	</servlet>
	<servlet-mapping>
		<servlet-name>DruidStatView</servlet-name>
		<url-pattern>/druid/*</url-pattern>
	</servlet-mapping>
```

###### 3、StatFilter

用于统计监控信息；如SQL监控、URI监控

```xml
需要给数据源中配置如下属性；可以允许多个filter，多个用，分割；如：

<property name="filters" value="stat,slf4j" />
```

系统中所有filter：

| 别名          | Filter类名                                              |
| ------------- | ------------------------------------------------------- |
| default       | com.alibaba.druid.filter.stat.StatFilter                |
| stat          | com.alibaba.druid.filter.stat.StatFilter                |
| mergeStat     | com.alibaba.druid.filter.stat.MergeStatFilter           |
| encoding      | com.alibaba.druid.filter.encoding.EncodingConvertFilter |
| log4j         | com.alibaba.druid.filter.logging.Log4jFilter            |
| log4j2        | com.alibaba.druid.filter.logging.Log4j2Filter           |
| slf4j         | com.alibaba.druid.filter.logging.Slf4jLogFilter         |
| commonlogging | com.alibaba.druid.filter.logging.CommonsLogFilter       |

**慢SQL记录配置**

```xml
<bean id="stat-filter" class="com.alibaba.druid.filter.stat.StatFilter">
    <property name="slowSqlMillis" value="10000" />
    <property name="logSlowSql" value="true" />
</bean>

使用 slowSqlMillis 定义慢SQL的时长，单位毫秒
```

##### 3、使用官方starter方式

###### 1、引入druid-starter

```xml
        <dependency>
            <groupId>com.alibaba</groupId>
            <artifactId>druid-spring-boot-starter</artifactId>
            <version>1.1.17</version>
        </dependency>
```

###### 2、分析自动配置

- 扩展配置项 **spring.datasource.druid**
- DruidSpringAopConfiguration.**class**,   监控SpringBean的；配置项：**spring.datasource.druid.aop-patterns**
- DruidStatViewServletConfiguration.**class**, 监控页的配置：**spring.datasource.druid.stat-view-servlet；默认开启**
- DruidWebStatFilterConfiguration.**class**, web监控配置；**spring.datasource.druid.web-stat-filter；默认开启**
- DruidFilterConfiguration.**class**}) 所有Druid自己filter的配置

```java
    private static final String FILTER_STAT_PREFIX = "spring.datasource.druid.filter.stat";
    private static final String FILTER_CONFIG_PREFIX = "spring.datasource.druid.filter.config";
    private static final String FILTER_ENCODING_PREFIX = "spring.datasource.druid.filter.encoding";
    private static final String FILTER_SLF4J_PREFIX = "spring.datasource.druid.filter.slf4j";
    private static final String FILTER_LOG4J_PREFIX = "spring.datasource.druid.filter.log4j";
    private static final String FILTER_LOG4J2_PREFIX = "spring.datasource.druid.filter.log4j2";
    private static final String FILTER_COMMONS_LOG_PREFIX = "spring.datasource.druid.filter.commons-log";
    private static final String FILTER_WALL_PREFIX = "spring.datasource.druid.filter.wall";
```

###### 3、配置示例

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/db_account
    username: root
    password: 123456
    driver-class-name: com.mysql.jdbc.Driver

    druid:
      aop-patterns: com.atguigu.admin.*  #监控SpringBean
      filters: stat,wall     # 底层开启功能，stat（sql监控），wall（防火墙）

      stat-view-servlet:   # 配置监控页功能
        enabled: true
        login-username: admin
        login-password: admin
        resetEnable: false

      web-stat-filter:  # 监控web
        enabled: true
        urlPattern: /*
        exclusions: '*.js,*.gif,*.jpg,*.png,*.css,*.ico,/druid/*'


      filter:
        stat:    # 对上面filters里面的stat的详细配置
          slow-sql-millis: 1000
          logSlowSql: true
          enabled: true
        wall:
          enabled: true
          config:
            drop-table-allow: false
```

SpringBoot配置示例

https://github.com/alibaba/druid/tree/master/druid-spring-boot-starter

配置项列表[https://github.com/alibaba/druid/wiki/DruidDataSource%E9%85%8D%E7%BD%AE%E5%B1%9E%E6%80%A7%E5%88%97%E8%A1%A8](https://github.com/alibaba/druid/wiki/DruidDataSource配置属性列表)

#### 3、整合MyBatis操作

https://github.com/mybatis

starter

SpringBoot官方的Starter：spring-boot-starter-*

第三方的： *-spring-boot-starter

```xml
<dependency>
    <groupId>org.mybatis.spring.boot</groupId>
    <artifactId>mybatis-spring-boot-starter</artifactId>
    <version>2.1.4</version>
</dependency>
```

![img](E:/java学习/springboot/SpringBoot2/assets/1606704096118-53001250-a04a-4210-80ee-6de6a370be2e.png)

##### 1、配置模式

- 全局配置文件
- SqlSessionFactory: 自动配置好了
- SqlSession：自动配置了 **SqlSessionTemplate 组合了SqlSession**
- @Import(**AutoConfiguredMapperScannerRegistrar**.**class**）；
- Mapper： 只要我们写的操作MyBatis的接口标准了 **@Mapper 就会被自动扫描进来**

```java
@EnableConfigurationProperties(MybatisProperties.class) ： MyBatis配置项绑定类。
@AutoConfigureAfter({ DataSourceAutoConfiguration.class, MybatisLanguageDriverAutoConfiguration.class })
public class MybatisAutoConfiguration{}

@ConfigurationProperties(prefix = "mybatis")
public class MybatisProperties
```

可以修改配置文件中 mybatis 开始的所有；

```yaml
# 配置mybatis规则
mybatis:
  config-location: classpath:mybatis/mybatis-config.xml  #全局配置文件位置
  mapper-locations: classpath:mybatis/mapper/*.xml  #sql映射文件位置
  
Mapper接口--->绑定Xml
<?xml version="1.0" encoding="UTF-8" ?>
<!DOCTYPE mapper
        PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN"
        "http://mybatis.org/dtd/mybatis-3-mapper.dtd">
<mapper namespace="com.atguigu.admin.mapper.AccountMapper">
<!--    public Account getAcct(Long id); -->
    <select id="getAcct" resultType="com.atguigu.admin.bean.Account">
        select * from  account_tbl where  id=#{id}
    </select>
</mapper>
```

配置 **private** Configuration **configuration**; mybatis.**configuration下面的所有，就是相当于改mybatis全局配置文件中的值**

```yaml
# 配置mybatis规则
mybatis:
#  config-location: classpath:mybatis/mybatis-config.xml
  mapper-locations: classpath:mybatis/mapper/*.xml
  configuration:
    map-underscore-to-camel-case: true
    
 可以不写全局；配置文件，所有全局配置文件的配置都放在configuration配置项中即可
```

- 导入mybatis官方starter
- 编写mapper接口。标准@Mapper注解
- 编写sql映射文件并绑定mapper接口
- 在application.yaml中指定Mapper配置文件的位置，以及指定全局配置文件的信息 （建议；**配置在mybatis.configuration**）

##### 2、注解模式

```java
@Mapper
public interface CityMapper {

    @Select("select * from city where id=#{id}")
    public City getById(Long id);

    public void insert(City city);

}
```

##### 3、混合模式

```java
@Mapper
public interface CityMapper {

    @Select("select * from city where id=#{id}")
    public City getById(Long id);

    public void insert(City city);

}
```

**最佳实战：**

- 引入mybatis-starter
- **配置application.yaml中，指定mapper-location位置即可**
- 编写Mapper接口并标注@Mapper注解
- 简单方法直接注解方式
- 复杂方法编写mapper.xml进行绑定映射
- *@MapperScan("com.atguigu.admin.mapper") 简化，其他的接口就可以不用标注@Mapper注解*

##### 4、整合 MyBatis-Plus 完成CRUD

###### 1、什么是MyBatis-Plus

[MyBatis-Plus](https://github.com/baomidou/mybatis-plus)（简称 MP）是一个 [MyBatis](http://www.mybatis.org/mybatis-3/) 的增强工具，在 MyBatis 的基础上只做增强不做改变，为简化开发、提高效率而生。

[mybatis plus 官网](https://baomidou.com/)

建议安装 **MybatisX** 插件 

###### 2、整合MyBatis-Plus

```xml
<dependency>
    <groupId>com.baomidou</groupId>
    <artifactId>mybatis-plus-boot-starter</artifactId>
    <version>3.4.1</version>
</dependency>
```

自动配置

- MybatisPlusAutoConfiguration 配置类，MybatisPlusProperties 配置项绑定。**mybatis-plus：xxx 就是对mybatis-plus的定制**
- **SqlSessionFactory 自动配置好。底层是容器中默认的数据源**
- **mapperLocations 自动配置好的。有默认值。classpath\*:/mapper/\**/\*.xml；任意包的类路径下的所有mapper文件夹下任意路径下的所有xml都是sql映射文件。  建议以后sql映射文件，放在 mapper下**
- **容器中也自动配置好了** **SqlSessionTemplate**
- **@Mapper 标注的接口也会被自动扫描；建议直接** @MapperScan(**"com.atguigu.admin.mapper"**) 批量扫描就行

**优点：**

-  只需要我们的Mapper继承 **BaseMapper** 就可以拥有crud能力

###### 3、CRUD功能

```java
    @GetMapping("/user/delete/{id}")
    public String deleteUser(@PathVariable("id") Long id,
                             @RequestParam(value = "pn",defaultValue = "1")Integer pn,
                             RedirectAttributes ra){

        userService.removeById(id);

        ra.addAttribute("pn",pn);
        return "redirect:/dynamic_table";
    }


    @GetMapping("/dynamic_table")
    public String dynamic_table(@RequestParam(value="pn",defaultValue = "1") Integer pn,Model model){
        //表格内容的遍历
//        response.sendError
//     List<User> users = Arrays.asList(new User("zhangsan", "123456"),
//                new User("lisi", "123444"),
//                new User("haha", "aaaaa"),
//                new User("hehe ", "aaddd"));
//        model.addAttribute("users",users);
//
//        if(users.size()>3){
//            throw new UserTooManyException();
//        }
        //从数据库中查出user表中的用户进行展示

        //构造分页参数
        Page<User> page = new Page<>(pn, 2);
        //调用page进行分页
        Page<User> userPage = userService.page(page, null);


//        userPage.getRecords()
//        userPage.getCurrent()
//        userPage.getPages()


        model.addAttribute("users",userPage);

        return "table/dynamic_table";
    }
```



```java
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper,User> implements UserService {


}

public interface UserService extends IService<User> {

}
```

### 2、NoSQL

Redis 是一个开源（BSD许可）的，内存中的数据结构存储系统，它可以用作数据库、**缓存**和消息中间件。 它支持多种类型的数据结构，如 [字符串（strings）](http://www.redis.cn/topics/data-types-intro.html#strings)， [散列（hashes）](http://www.redis.cn/topics/data-types-intro.html#hashes)， [列表（lists）](http://www.redis.cn/topics/data-types-intro.html#lists)， [集合（sets）](http://www.redis.cn/topics/data-types-intro.html#sets)， [有序集合（sorted sets）](http://www.redis.cn/topics/data-types-intro.html#sorted-sets) 与范围查询， [bitmaps](http://www.redis.cn/topics/data-types-intro.html#bitmaps)， [hyperloglogs](http://www.redis.cn/topics/data-types-intro.html#hyperloglogs) 和 [地理空间（geospatial）](http://www.redis.cn/commands/geoadd.html) 索引半径查询。 Redis 内置了 [复制（replication）](http://www.redis.cn/topics/replication.html)，[LUA脚本（Lua scripting）](http://www.redis.cn/commands/eval.html)， [LRU驱动事件（LRU eviction）](http://www.redis.cn/topics/lru-cache.html)，[事务（transactions）](http://www.redis.cn/topics/transactions.html) 和不同级别的 [磁盘持久化（persistence）](http://www.redis.cn/topics/persistence.html)， 并通过 [Redis哨兵（Sentinel）](http://www.redis.cn/topics/sentinel.html)和自动 [分区（Cluster）](http://www.redis.cn/topics/cluster-tutorial.html)提供高可用性（high availability）。

#### 1、Redis自动配置

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-redis</artifactId>
</dependency>
```

![img](/assets/1606745732785-17d1227a-75b9-4f00-a3f1-7fc4137b5113.png)



自动配置：

- RedisAutoConfiguration 自动配置类。RedisProperties 属性类 --> **spring.redis.xxx是对redis的配置**
- 连接工厂是准备好的。**Lettuce**ConnectionConfiguration、**Jedis**ConnectionConfiguration
- **自动注入了RedisTemplate**<**Object**, **Object**> ： xxxTemplate；
- **自动注入了StringRedisTemplate；k：v都是String**
- **key：value**
- **底层只要我们使用** **StringRedisTemplate、RedisTemplate就可以操作redis**

**redis环境搭建**

**1、阿里云按量付费redis。经典网络**

**2、申请redis的公网连接地址**

**3、修改白名单  允许0.0.0.0/0 访问**

#### 2、RedisTemplate与Lettuce

```java
    @Test
    void testRedis(){
        ValueOperations<String, String> operations = redisTemplate.opsForValue();

        operations.set("hello","world");

        String hello = operations.get("hello");
        System.out.println(hello);
    }
```

#### 3、切换至jedis

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-redis</artifactId>
</dependency>

<!--        导入jedis-->
<dependency>
    <groupId>redis.clients</groupId>
    <artifactId>jedis</artifactId>
</dependency>

spring:
  redis:
      host: r-bp1nc7reqesxisgxpipd.redis.rds.aliyuncs.com
      port: 6379
      password: lfy:Lfy123456
      client-type: jedis
      jedis:
        pool:
          max-active: 10
```

## 04、单元测试

### 1、JUnit5的变化

**SPringBoot 2.2.0版本开始引入 JUnit5作为单元测试默认库**

作为最新版本的JUnit框架，JUnit5与之前版本的JUnit框架有很大的不同。由三个不同子项目的几个不同模块组成。

> **JUnit5 = JUnit Platform + JUnit Jupiter + JUnit Vintage**

**JUnit Platform：**JUnit Platform是在JVM上启动测试框架的基础，不仅支持JUnit自制的测试引擎，其他测试引擎也都可以接入

**JUnit Jupiter：**JUnit Jupiter提供了JUnit5的新的编程模型，是JUnit5新特性的核心。内部包含了一个测试引擎，用于在JUnit Platform上运行。

**Junit Vintage：**由于JUnit已经发展多年，为了照顾老的项目，JUnit Vintage提供了兼容Junit4.x，Junit3.x的测试引擎。

[![img](https://github.com/lxcl96/SpringBoot/raw/master/Note/img/image-20220916153703620.png)](https://github.com/lxcl96/SpringBoot/blob/master/Note/img/image-20220916153703620.png)

**注意：SpringBoot2.4以上版本移除了默认对Junit Vintage**的依赖，所以如果需要兼容JUnit 4需要自行引入**Junit Vintage**（否则不能使用JUinit4的`@Test`）

> JUnit 5’s Vintage Engine Removed from `spring-boot-starter-test`
>
> If you upgrade to Spring Boot 2.4 and see test compilation errors for JUnit classes such as `org.junit.Test`, this may be because JUnit 5’s vintage engine has been removed from `spring-boot-starter-test`. The vintage engine allows tests written with JUnit 4 to be run by JUnit 5. If you do not want to migrate your tests to JUnit 5 and wish to continue using JUnit 4, add a dependency on the Vintage Engine, as shown in the following example for Maven:
>
> ```xml
> <dependency>
>     <groupId>org.junit.vintage</groupId>
>     <artifactId>junit-vintage-engine</artifactId>
>     <scope>test</scope>
>     <exclusions>
>         <exclusion>
>             <groupId>org.hamcrest</groupId>
>             <artifactId>hamcrest-core</artifactId>
>         </exclusion>
>     </exclusions>
> </dependency>
> ```

[![img](assets/image-20220916154310236.png)

### 2、使用JUnit 5

- 引入`spring-boot-starter-test`场景启动器，

  ```xml
  <!-- 如果有需要，引入JUnit4兼容即- Junit Vintage-->
  <dependency>
      <groupId>org.springframework.boot</groupId>
      <artifactId>spring-boot-starter-test</artifactId>
      <scope>test</scope>
  </dependency>
  ```

  

- 创建测试类 （如果是使用IDEA的 spring initializer 也会自动创建）

  ```java
  import org.junit.jupiter.api.Test;//junit5核心
  
  @SpringBootTest //替代之前的 @SpringBootTest + @RunWith(SpringTest.class)
  class Boot05WebAdminApplicationTests {
  
      @Test
      void contextLoads() {
  
      }
  
  }
  ```

  

- 方法中直接使用

  > - 方法上直接标注@Test方法
  > - Junit类具有spring的功能，如需要ioc组件，测试类中自动注入即可
  > - 甚至可以在方法上开启事务`@Transactional`，测试完会自动回滚

### 3、JUnit5注解

JUnit5的注解与JUnit4的注解有所变化，官方连接文档：[JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/#writing-tests-annotations)

- **@Test：**表示方法是测试方法。但是与JUnit4的@Test不同，它的职责非常单一，不能声明任何属性，拓展的测试将会由JUnit Jupiter提供额外测试
- **@ParameterizedTest：**标识方法是参数化测试
- **@RepeatedTest：**表示方法可以重复执行，指定次数会自动运行指定次数
- **@DisplayName：**为测试类或测试方法设置展示名称
- **@BeforeEach：**表示在每个单元测试之前执行
- **@AfterEach：**表示在每个单元测试之后执行
- **@BeforeAll：**表示在所有单元测试之前执行
- **@AfterAll：**表示在所有单元测试之后执行
- **@Tag：表示单元测试类别，类似于JUnit4中的@Categories**
- **@Disabled：表示测试类或测试方法不执行，类似于JUnit4中的@Ignore**
- **@Timeout：**表示测试方法运行如果超过指定时间将会返回错误
- **@ExtendWith：为当前测试类或测试方法提供扩展类引用，类似于JUnit4中的@RunWith**

```java
//@SpringBootTest//加了此注解才能整合SpringBoot的功能，而里面恰好是有
@DisplayName("测试Junit5类")
public class Junit5Test {

    @Test
    @DisplayName("测试displayName注解")
    public void testDisplayName() {
        System.out.println(1);
    }

    @Test
    //@Disabled //表示该测试方法被忽略
    public void test2() {
        System.out.println(2);
    }

    @BeforeEach
    @DisplayName("测试beforeEach注解")
    public void testBeforeEach() {
        System.out.println("每一个开始前");
    }

    @AfterEach
    @DisplayName("测试afterEach注解")
    public void testAfterEach() {
        System.out.println("每一个开始后");
    }

    @BeforeAll
    @DisplayName("测试beforeAll注解")
    public static void testBeforeAll() {
        System.out.println("所有开始之前");
    }

    @AfterAll
    @DisplayName("测试afterAll注解")
    public static void testAfterAll() {
        System.out.println("所有结束之后");
    }
}
```

![img](assets/image-20220916162113564.png)

### 4、断言（assertions）

官方链接：[JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/#writing-tests-assertions)

**作用：检查业务逻辑返回的数据是否合理**

**所有的测试运行结束以后，会有一个详细地测试报告**

断言（assertions）是测试方法中的核心部分，用于对测试需求满足的条件进行验证。**这些断言方法都是`org.junit.jupiter.api.Assertions`的静态方法**。JUnit 5 内置的断言可以分为以下几个类别：

#### 4.1、简单断言

> 用来对单个值进行简单的验证。如：
>
> | 方法            | 说明                                 |
> | --------------- | ------------------------------------ |
> | assertEquals    | 判断两个对象或两个原始类型是否相等   |
> | assertNotEquals | 判断两个对象或两个原始类型是否不相等 |
> | assertSame      | 判断两个对象引用是否指向同一个对象   |
> | assertNotSame   | 判断两个对象引用是否指向不同的对象   |
> | assertTrue      | 判断给定的布尔值是否为 true          |
> | assertFalse     | 判断给定的布尔值是否为 false         |
> | assertNull      | 判断给定的对象引用是否为 null        |
> | assertNotNull   | 判断给定的对象引用是否不为 null      |

> ```java
> @Test
> @DisplayName("测试简单断言")
> void testSimpleAssertions() {
>     int sum = sum(1, 3);
>     Assertions.assertEquals(5,sum,"要求必须是5");
> }
> int sum(int i,int j) {
>     return i + j;
> }
> ```
>
> 
>
> ![img](assets/image-20220919094759290.png)

#### 4.2、数组断言

用于判断两个数组是否元素相同（地址可以不同）

```java
@Test
@DisplayName("测试数组断言")
void testArrayAssertions() {
    Assertions.assertArrayEquals(new int[]{1,2},new int[]{2,1},"数组元素不一样");
}
```

![img](assets/image-20220919100319842.png)

#### 4.3、组合断言

必须同时满足一组断言

```java
@Test
@DisplayName("测试组合断言")
void testAllAssertions() {
    //必须满足所有断言
    Assertions.assertAll("第一组条件" ,
                         () -> Assertions.assertTrue(true) ,//lambda表达式	
                         () -> Assertions.assertNull(null));
}
```

#### 4.4、异常断言

出现了指定异常就不会报错，否则就会报错

```java
@Test
@DisplayName("异常断言")
void testExceptionAssertions(){
    //类似于异常捕获，如果不出现才会报错，出现了指定异常就不会报错
    Assertions.assertThrows(ArithmeticException.class,
            () -> {int i = 10/ 1;},
            "业务逻辑居然正确运行了！");

    System.out.println("end");
}
```

![img](assets/image-20220919102556195.png)

#### 4.5、超时断言

超过指定时间，会报错

```java
@Test
@DisplayName("测试超时断言")
void testTimeOutAssertions() {
    Assertions.assertTimeout(Duration.ofSeconds(1),
            () -> {Thread.sleep(3000);},
            "超过1秒钟");
}
```

![img](assets/image-20220919103240369.png)

#### 4.6、快速失败

```java
@Test
@DisplayName("测试快速失败")
void testFail() {
    Assertions.fail("测试提前结束");
    System.out.println("end");
}
```

![img](assets/image-20220919103903944.png)

### 5、前置条件（assumptions）

官方链接：[JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/#writing-tests-assumptions)

JUnit 5 中的前置条件（assumptions【假设】）类似于断言，不同之处在于**不满足的断言会使得测试方法失败**，而**不满足的前置条件只会使得测试方法的执行终止**。前置条件可以看成是测试方法执行的前提，当该前提不满足时，就没有继续执行的必要。

> 测试方法标注了`@Disabled`和使用了前置条件正常退出的，在Maven测试中都是提示 skiped 跳过而不是failed失败。

```java
@Test
@DisplayName("测试前置条件")
void testAssumptions() {
    Assumptions.assumeTrue(false,"为true才能正常执行，当前为false，开始退出。");
    System.out.println("end");
}
```

![img](assets/image-20220919105746054.png)

### 6、嵌套测试

官方链接：[JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/#writing-tests-nested)

JUnit 5 可以通过 Java 中的内部类和`@Nested` 注解实现嵌套测试，从而可以更好的把相关的测试方法组织在一起。在内部类中可以使用`@BeforeEach` 和@`AfterEach`注解，而且嵌套的层次没有限制。

```java
package com.ly.admin;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import java.util.EmptyStackException;
import java.util.Stack;
import static org.junit.jupiter.api.Assertions.*;


@DisplayName("嵌套测试")
public class TestingAStackDemo {


    Stack<Object> stack;

    @Test
    @DisplayName("is instantiated with new Stack()")
    void isInstantiatedWithNew() {
        new Stack<>();//new了但是没有赋值给stack
        /**
         * 嵌套测试情况下，外层的Test不能驱动内层的Before(After)Each/All之类的注解方法
         */
        assertNull(stack);
    }

    @Nested
    @DisplayName("when new")
    class WhenNew {

        @BeforeEach
        void createNewStack() {
            stack = new Stack<>();
        }

        @Test
        @DisplayName("is empty")
        void isEmpty() {
            assertTrue(stack.isEmpty());
        }

        @Test
        @DisplayName("throws EmptyStackException when popped")
        void throwsExceptionWhenPopped() {
            assertThrows(EmptyStackException.class, stack::pop);
        }

        @Test
        @DisplayName("throws EmptyStackException when peeked")
        void throwsExceptionWhenPeeked() {
            assertThrows(EmptyStackException.class, stack::peek);
        }

        @Nested
        @DisplayName("after pushing an element")
        class AfterPushing {

            String anElement = "an element";

            /**
             * 嵌套测试情况下，内部类（即里层）的Test可以驱动外层的Before(After)Each/All之类的注解方法
             */
            @BeforeEach
            void pushAnElement() {
                stack.push(anElement);//因为外层类已经给stack赋值对象了
            }

            @Test
            @DisplayName("it is no longer empty")
            void isNotEmpty() {
                assertFalse(stack.isEmpty());
            }

            @Test
            @DisplayName("returns the element when popped and is empty")
            void returnElementWhenPopped() {
                assertEquals(anElement, stack.pop());
                assertTrue(stack.isEmpty());
            }

            @Test
            @DisplayName("returns the element when peeked but remains not empty")
            void returnElementWhenPeeked() {
                assertEquals(anElement, stack.peek());
                assertFalse(stack.isEmpty());
            }
        }
    }
}
```

![img](assets/image-20220919113106273.png)

### 7、参数化测试



官方链接：[JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/#writing-tests-parameterized-tests)

参数化测试是JUnit5很重要的一个新特性，它使得用不同的参数多次运行测试成为了可能，也为我们的单元测试带来许多便利。

利用`@ValueSource`等注解，指定入参，我们将可以使用不同的参数进行多次单元测试，而不需要每新增一个参数就新增一个单元测试吗，省去很多冗余代码。

- **`@ValueSource`**：为参数化测试指定入参来源，支持八大基础类以及String类型，Class类型
- **`@NullSource`**：表示为参数化测试提供一个null的入参
- **`@EnumSource`**：表示为参数化测试提供一个枚举入参
- **`@CSvFileSource`**：表示读取指定CSV文件内容作为参数化测试入参
- **`@MethodSource`**：表示读取指定方法的返回值作为参数化测试入参（注意方法返回需要的是一个流）

> 当然如果参数化测试仅仅只能做到指定普通的入参还达不到让我觉得惊艳的地步。让我真正感到他的强大之处的地方在于他可以支持外部的各类入参。如:***CSV,YML,JSON 文件甚至方法的返回值也可以作为入参***。只需要去实现**ArgumentsProvider**接口，任何外部文件都可以作为它的入参。

```java
@NullSource//null值
@ValueSource(ints = {1,2,3,4,5})//八大基础类型和String，class类型
@MethodSource(value = {"StringProvider"})//方法返回值参数，注意必须为stream形式
@EnumSource(HttpStatus.class)//枚举类中所有类型均测试
@ParameterizedTest()
@DisplayName("参数化测试")
void testParameterizedTest(Object obj) {
System.out.println("obj=" + obj + ", class=" + obj.getClass());
}


static Stream<String> StringProvider(){
return Stream.of("apple","banana");
}
```

[![img](assets/image-20220919133003373.png)](https://github.com/lxcl96/SpringBoot/blob/master/Note/img/image-20220919133003373.png)

### 8、迁移指南（从JUnit 4 迁移到JUnit 5）

官方链接：[JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/#migrating-from-junit4)

在进行迁移的时候需要注意如下的变化：

- 注解在 org.junit.jupiter.api 包中，断言在 org.junit.jupiter.api.Assertions 类中，前置条件在 org.junit.jupiter.api.Assumptions 类中。
- 把@Before 和@After 替换成@BeforeEach 和@AfterEach。
- 把@BeforeClass 和@AfterClass 替换成@BeforeAll 和@AfterAll。
- 把@Ignore 替换成@Disabled。
- 把@Category 替换成@Tag。
- 把@RunWith、@Rule 和@ClassRule 替换成@ExtendWith。

------

## 05、指标监控

### 1、Spring Boot Actuator

#### 1.1、简介

未来每一个微服务在云上部署后，我们都需要对其进行监控Monitor、追踪Trace、审计Audit、控制Control等。SpringBoot就抽取了Actuator场景，使得我们每个微服务快速引用即可获得生产级别的应用监控、审计等功能。

#### 1.2、版本区别

SpringBoot 1 内部引入的就是Actuator 1版本，SpringBoot 2 内部引入的是就是Actuator 2版本。

[![img](https://github.com/lxcl96/SpringBoot/raw/master/Note/img/image-20220919135256222.png)](https://github.com/lxcl96/SpringBoot/blob/master/Note/img/image-20220919135256222.png)

#### 1.3、使用Spring Boot Actuator

对SpringBoot的微服务进行Monitoring监控，Metrics指标、Auditing审计等等

官方链接：[Production-ready Features (spring.io)](https://docs.spring.io/spring-boot/docs/current/reference/html/actuator.html#actuator)

- 引入场景起动器starter

  > ```xml
  > <!-- actuator指标监控-->
  > <dependency>
  >     <groupId>org.springframework.boot</groupId>
  >     <artifactId>spring-boot-starter-actuator</artifactId>
  > </dependency>
  > ```
  >
  > 
  >
  > ![img](assets/image-20220919140730202.png)

- 启动当前应用，即可访问Actuator各个监控项

  > 浏览器输入：http://localhost:8080/actuator/**

- yaml配置文件中，暴露所有监控信息到HTTP （**前缀 "management"**）

  > 因为所有的Endpoint（除了health）默认都是暴露到JMX（即java的jconsole中），为了方便查看，开启暴露到HTTP
  >
  > ![img](assets/image-20220919144513334.png)
  >
  >  
  >
  > ![img](assets/image-20220919144747410.png)
  >
  > ```yml
  > management:
  >   endpoints:
  >     web:
  >       base-path: /actuator
  >       exposure:
  >         include: '*' # *表示以web方式暴露所以端点
  >     enabled-by-default: true # 开启所有默认监控端点（不配置也可以），不过为了安全建议改成false，需要哪个Endpoint就开启哪个就行了
  >   endpoint: # 单独一个端点配置
  >     health:
  >       show-details: always
  >       enabled: true
  >     info:
  >       enabled: true
  >     metrics:
  >       enabled: true
  > ```
  >
  > 

- 测试访问actuator下的所以监控端点

  > **访问格式：http://localhost:8080/actuator/【endpoint】/[detailPath]**
  >
  > http://localhost:8080/actuator/beans
  >
  > http://localhost:8080/actuator/configprops
  >
  > http://localhost:8080/actuator/metrics
  >
  > http://localhost:8080/actuator/metrics/jvm.gc.pause
  >
  > 。。。。。。

#### 1.4、可视化

https://github.com/codecentric/spring-boot-admin

### 2、Actuator Endpoint（指标端点）

#### 2.1、***最常用的端点 Endpoint***

| EndpointName       | 描述                                                         |
| ------------------ | ------------------------------------------------------------ |
| `auditevents`      | 暴露当前应用程序的审核事件信息。需要一个`AuditEventRepository组件`。 |
| `beans`            | 显示应用程序中所有Spring Bean的完整列表。                    |
| `caches`           | 暴露可用的缓存。                                             |
| `conditions`       | 显示自动配置的所有条件信息，包括匹配或不匹配的原因。         |
| `configprops`      | 显示所有`@ConfigurationProperties`。                         |
| `env`              | 暴露Spring的属性`ConfigurableEnvironment`                    |
| `flyway`           | 显示已应用的所有Flyway数据库迁移。 需要一个或多个`Flyway`组件。 |
| `health`           | 显示应用程序运行状况信息。                                   |
| `httptrace`        | 显示HTTP跟踪信息（默认情况下，最近100个HTTP请求-响应）。需要一个`HttpTraceRepository`组件。 |
| `info`             | 显示应用程序信息。                                           |
| `integrationgraph` | 显示Spring `integrationgraph` 。需要依赖`spring-integration-core`。 |
| `loggers`          | 显示和修改应用程序中日志的配置。                             |
| `liquibase`        | 显示已应用的所有Liquibase数据库迁移。需要一个或多个`Liquibase`组件。 |
| `metrics`          | 显示当前应用程序的“指标”信息。                               |
| `mappings`         | 显示所有`@RequestMapping`路径列表。                          |
| `scheduledtasks`   | 显示应用程序中的计划任务。                                   |
| `sessions`         | 允许从Spring Session支持的会话存储中检索和删除用户会话。需要使用Spring Session的基于Servlet的Web应用程序。 |
| `shutdown`         | 使应用程序正常关闭。默认禁用。                               |
| `startup`          | 显示由`ApplicationStartup`收集的启动步骤数据。需要使用`SpringApplication`进行配置`BufferingApplicationStartup`。 |
| `threaddump`       | 执行线程转储。                                               |

如果您的应用程序是Web应用程序（Spring MVC，Spring WebFlux或Jersey），则可以使用以下附加端点：

| ID           | 描述                                                         |
| ------------ | ------------------------------------------------------------ |
| `heapdump`   | 返回`hprof`堆转储文件。                                      |
| `jolokia`    | 通过HTTP暴露JMX bean（需要引入Jolokia，不适用于WebFlux）。需要引入依赖`jolokia-core`。 |
| `logfile`    | 返回日志文件的内容（如果已设置`logging.file.name`或`logging.file.path`属性）。支持使用HTTP`Range`标头来检索部分日志文件的内容。 |
| `prometheus` | 以Prometheus服务器可以抓取的格式公开指标。需要依赖`micrometer-registry-prometheus`。 |

**最常用的Endpoint：***

> - **`health` ：健康状况**
> - **`Metrics` ：运行时指标**
> - **`Loggers` ：日志记录**

#### 2.2、Health Endpoint

健康检查端点，我们一般用于在云平台。平台会定时的检查应用的健康状况，我们就需要Health Endpoint可以为平台返回当前应用的一系列组件健康状况的集合。

重要的几点：

- Health Endpoint返回的结果，是一系列健康检查后的一个汇总报告（**所有的全健康才健康**）
- 很多的健康检查默认已经自动配置好了，比如：数据库、redis等
- 可以很容易的添加自定义的健康检查机制

```yml
# 开启health端点的详细配置
management:
  endpoint: # 单独一个端点配置
    health:
      show-details: always
```

![img](assets/image-20220919152343006.png)

#### 2.3、Metrics Endpoint

提供详细的、层级的 、空间指标信息，这些信息可以被push（主动推送）或者pull（被动获取）方式得到：

- 通过Metrics对接多种监控系统
- 简化核心Metrics开发
- 添加自定义Metrics或者扩展已有Metrics

![img](assets/image-20220919153003391.png)

\```json // 所有默认可以采集的指标信息 { "names": [ "application.ready.time", "application.started.time", "disk.free", "disk.total", "executor.active", "executor.completed", "executor.pool.core", "executor.pool.max", "executor.pool.size", "executor.queue.remaining", "executor.queued", "http.server.requests", "jvm.buffer.count", "jvm.buffer.memory.used", "jvm.buffer.total.capacity", "jvm.classes.loaded", "jvm.classes.unloaded", "jvm.gc.live.data.size", "jvm.gc.max.data.size", "jvm.gc.memory.allocated", "jvm.gc.memory.promoted", "jvm.gc.overhead", "jvm.gc.pause", "jvm.memory.committed", "jvm.memory.max", "jvm.memory.usage.after.gc", "jvm.memory.used", "jvm.threads.daemon", "jvm.threads.live", "jvm.threads.peak", "jvm.threads.states", "logback.events", "process.cpu.usage", "process.start.time", "process.uptime", "system.cpu.count", "system.cpu.usage", "tomcat.sessions.active.current", "tomcat.sessions.active.max", "tomcat.sessions.alive.max", "tomcat.sessions.created", "tomcat.sessions.expired", "tomcat.sessions.rejected" ] } ```

#### 2.4、***定制Endpoint***

##### 1、定制Health信息

只需要实现`HealthIndicator`接口，或者继承其抽象类`AbstractHealthIndicator`均可以。

- 继承其抽象类`AbstractHealthIndicator`，定义自己的Health Endpoint，**注意类名结尾必须为HealthIndicator，表示为哪个类型的Endpoint**

- 将当前Health Endpoint加入到容器中

  > ```java
  > @Component
  > //类的后缀名  必须为HealthIndicator
  > public class MyComponentHealthIndicator extends AbstractHealthIndicator {
  >     private final Logger log = LoggerFactory.getLogger(MyComponentHealthIndicator.class);
  > 
  >     	/**
  >      * 编写自己的业务健康检查方法
  >      * @param builder 不可变 Health 实例的生成器
  >      * @throws Exception 异常
  >      */
  >     @Override
  >     protected void doHealthCheck(Health.Builder builder) throws Exception {
  >         //比如测试数据库的连接，文件存不存在等等
  >         if (new File("E:\\java学习\\springboot\\SpringBoot2\\SpringBoot2核心技术.md").exists()) {
  >             log.info("E:\\java学习\\springboot\\SpringBoot2\\SpringBoot2核心技术.md   文件存在");
  >             builder.up();
  >         } else {
  >             log.info("E:\\java学习\\springboot\\SpringBoot2\\SpringBoot2核心技术.md   文件不存在");
  >             builder.down();
  >         }
  >         builder.withDetail("fileName","SpringBoot2核心技术.md")
  >                 .withDetail("path","E:\\java学习\\springboot\\SpringBoot2\\SpringBoot2核心技术.md")
  >                 .withDetail("directory","E:\\java学习\\springboot\\SpringBoot2");
  >     }
  > }
  > ```
  > 
  > 
  
- 访问`http://localhost:8080/actuator/health`，即可看到自定义Health Endpoint成员

  ![image-20251019192945315](assets/image-20251019192945315.png)

##### 2、定制info信息

###### 方法1：yaml配置文件中配置

```yaml
# 写的什么属性，前端就展示什么（appName等也都是自定义的）
info:
  appName: boot-admin
  appVersion: 1.0
  msg: hello world
  mavenProjectName: @project.artifactId@  # 根据当前maven的pom.xml按照层级取值
  mavenParent: @project.parent@

# springboot2.6后默认不开启info了，需要自己去management.info.env.enabled下开启yaml配置文件中才能生效
management:
  info:
    env:
      enabled: true
```

###### 方法2：编写一个类，实现`InfoContributor`接口，并放在容器中

- 编写一个类，实现`InfoContributor`接口

- 将这个类放在ioc容器中

  > ```java
  > @Component
  > public class AppInfoContributor implements InfoContributor {
  >     @Override
  >     public void contribute(Info.Builder builder) {
  >         builder.withDetail("appName","boot-admin")
  >                 .withDetail("aaaa","aaaaa")
  >                 .withDetail("bbb",1111)
  >                 .withDetail("tag",true);
  >    	}
  > }
  > ```
  >
  > 

- 测试访问

  > ![img](assets/image-20220919170856073.png)

##### 3、定制Metrics

***a、SpringBoot支持自动适配的Metrics***

> - JVM metrics, report utilization of:
>   - Various memory and buffer pools
>   - Statistics related to garbage collection
>   - Threads utilization
>   - Number of classes loaded/unloaded
> - CPU metrics
> - File descriptor metrics
> - Kafka consumer and producer metrics
> - Log4j2 metrics: record the number of events logged to Log4j2 at each level
> - Logback metrics: record the number of events logged to Logback at each level
> - Uptime metrics: report a gauge for uptime and a fixed gauge representing the application’s absolute start time
> - Tomcat metrics (`server.tomcat.mbeanregistry.enabled` must be set to `true` for all Tomcat metrics to be registered)
> - [Spring Integration](https://docs.spring.io/spring-integration/docs/5.4.1/reference/html/system-management.html#micrometer-integration) metrics

***b、增加定制的Metrics***

**方法 1：有参构造器注入**

> 比如统计一下`insertOne()`函数调用的次数
>
> ```java
> @Service
> public class CityService {
>     @Autowired
>     private CityMapper cityMapper;
>     private Counter counter;
>     //1、通过有参构造器，利用第三方micrometer添加metrics指标
>     public CityService(MeterRegistry meterRegistry){
>         //参数就是ip:port/actuator/metrics中展示的
>         counter = meterRegistry.counter("CityService.insertOne.count");
>     }
>     public City getCityById(Long id) {
>         return cityMapper.getCItyById(id);
>     }
> 
>     public void insertOne(City city) {
>         //2、每次调用insertOne方法，都增加1次计数
>         counter.increment();
>         int insert = cityMapper.insert(city);
>         System.out.println("insert " + insert);
>     }
> }
> ```
>
> 
>
> 访问地址：[localhost:8080/actuator/metrics](http://localhost:8080/actuator/metrics)
>
> ![img](assets/image-20220920102907470.png)
>
> 发送对应请求，发现value值增加了：
>
> ![img](assets/image-20220920103222206.png)

**方法 2：配置类中添加组件方式**

> ```java
> @Bean
> MeterBinder queueSize(Queue queue) {
>     //在metrics中添加一个queueSize的指标
>     return (registry) -> Gauge.builder("queueSize", queue::size).register(registry);
> }
> ```
>
> 
>
> ![img](assets/image-20220920104116571.png)

##### 4、定制Endpoint（即类似info，health，metrics）

> - 编写自己的Endpoint
>
>   ```java
>   //1、放在容器中
>   @Component
>   //2、标注@Endpoint注解，并起一个名字
>   //绑定自定义的配置文件
>   @ConfigurationProperties(prefix = "myservice")
>   @Endpoint(id = "myService") //和info、health、metrics同级别的
>   public class MyServiceEndpoint {
>   	  
>       //3、定义read操作
>       @ReadOperation
>       public Map getDockerInfo(){
>           return singletonMap("info","docker started...");
>       }
>   	//4、定义write操作
>       @WriteOperation
>       private void restartDocker(){
>           System.out.println("docker restarted....");
>       }
>     
>   }
>   ```
>
>   
>
> - 把自己的Endpoint暴露到外面浏览器中（yaml中配置，默认自定义的Endpoint都是开启的）
>
> - 访问地址：[localhost:8080/actuator](http://localhost:8080/actuator)
>
>   ![img](assets/image-20220920105647636.png)

##### 5、其他

场景：开发**ReadinessEndpoint**来管理程序是否就绪，或者**Liveness**、**Endpoint**来管理程序是否存活；

当然，这个也可以直接使用 https://docs.spring.io/spring-boot/docs/current/reference/html/production-ready-features.html#production-ready-kubernetes-probes

##### 6、大屏展示项目

官方连接：https://github.com/codecentric/spring-boot-admin

> - 监控系统项目spring-boot-admin引入依赖
>
>   ```xml
>   <dependency>
>       <groupId>de.codecentric</groupId>
>       <artifactId>spring-boot-admin-starter-server</artifactId>
>       <version>2.5.1</version>
>   </dependency>
>   ```
>
>   - 同一台机器记得修改端口号，防止冲突
>
> - 客户端微服务项目（自己的项目）引入客户端依赖，便于监控系统spring-boot-admin进行采集
>
>   ```xml
>  <!-- 引入监控spring-boot-admin 依赖，表示当前微服务被监控系统收集-->
>   <dependency>
>       <groupId>de.codecentric</groupId>
>       <artifactId>spring-boot-admin-starter-client</artifactId>
>       <version>2.5.1</version>
>   </dependency>
>   ```
> 
> - 在客户端（自己的项目）的yml配置文件中，指明监控系统网址（即向哪个网站暴露指标数据）
>
>     ```yml
>  # 表示监控系统的网址就是 http://localhost:8888，客户端暴露监控数据到这儿
>   spring.boot.admin.client.url=http://localhost:8888
>  
>   # 一定要开启以web方式暴露所有
>   # management.endpoints.web.exposure.include=*
>   
>         # 微服务客户端的地址 使用客户端的ip而不是hostname
>   spring.boot.admin.client.instance.prefer-ip=true
>   
>     # 定义微服务的名称，方便在监控系统中显示
>     spring.application.name=boot05-web-admin
>   ```
> 
> - 启动客户端（自己的项目）和监控系统项目
> 
>   ![img](assets/image-20220920144235467.png)

------

## 06、原理解析

Spring Core Features ：https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features

### 1、Profile

为了方便多环境适配，springboot简化了profile功能。

#### 1.1、application-profile 指定环境配置文件

- 默认配置文件 `application.yaml/yml/properties`任何时候都会被加载
- 指定环境配置文件 `application-{env}.yaml`
- 激活指定配置环境
  - 配置文件激活
  - 命令行激活java -jar xxx.jar --spring.profiles.active=prod --person.name=haha
    - 修改配置文件的任意值，命令行优先
- 默认配置与环境配置同时生效
- 同名配置项，profile配置优先

***方法1：默认配置文件指定环境profile***

![img](assets/image-20220920153905454.png)

***方法2：已经打好包的命令行指定***

注意，此方法为方法1的延续，即必须存在指定的环境profile配置文件。

![img](assets/image-20220920154752159.png)

#### 1.2、@Profile 根据环境装载ioc组件

```java
@Data
@Component
@Profile("product") //配置文件指定激活环境为 product则将此组件加入到容器中
@ConfigurationProperties(prefix = "person")//从配置文件中自动填充属性
public class Boss implements Person{
    private String name;
    private int age;
}

@Data
@Component
@Profile("test")//配置文件指定激活环境为 ptest则将此组件加入到容器中
@ConfigurationProperties(prefix = "person")//从配置文件中自动填充属性
public class Worker implements Person{
    private String name;
    private int age;
}
```

#### 1.3、profile分组

就是在基础的application配置文件中，将多个profile环境分到同一组，启动服务时可以以组为单位启动。（同时激活多个profile配置文件）

注意：profile组启动时所有环境的配置文件均会生效，如果出现属性重复配置则以最后一个环境的为准【组下标大的】

> - 测试环境`application-test.yaml`配置
>
>   ```
>   person:
>     age: 19
>   server:
>     port: 7777
>   ```
>
>   
>
> - 先行版环境`application-preview.yaml`配置
>
>   ```
>   person:
>     name: 先行版-张三
>   server:
>     port: 10086
>   ```
>
>   
>
> - 基础的配置文件`application.properties`中指明profile组，并激活
>
>   ```
>   # 指定激活的profile环境  【以组为单位启动】
>   spring.profiles.active=myTest
>   # myTest为组名，多环境同时生效且重复属性以最后的配置文件为准
>   spring.profiles.group.myTest[0]=test
>   spring.profiles.group.myTest[1]=preview
>   ```
>
>   
>
> - 访问测试
>
>   ![img](assets/image-20220920162527315.png)

### 2、外部化配置

官方连接：https://docs.spring.io/spring-boot/docs/2.7.1/reference/html/features.html#features.external-config

#### 2.1、外部配置源

常用：**Java Properties文件、YAML文件、环境变量、命令行参数**

> ***Spring Boot 官方文档：***
>
> Spring Boot uses a very particular `PropertySource` order that is designed to allow sensible overriding of values. Properties are considered in the following order (with values from lower items overriding earlier ones):
>
> 1. Default properties (specified by setting `SpringApplication.setDefaultProperties`).
> 2. [`@PropertySource`](https://docs.spring.io/spring-framework/docs/5.3.21/javadoc-api/org/springframework/context/annotation/PropertySource.html) annotations on your `@Configuration` classes. Please note that such property sources are not added to the `Environment` until the application context is being refreshed. This is too late to configure certain properties such as `logging.*` and `spring.main.*` which are read before refresh begins.
> 3. Config data (such as `application.properties` files). （最常用）
> 4. A `RandomValuePropertySource` that has properties only in `random.*`.
> 5. OS environment variables.
> 6. Java System properties (`System.getProperties()`).
> 7. JNDI attributes from `java:comp/env`.
> 8. `ServletContext` init parameters.
> 9. `ServletConfig` init parameters.
> 10. Properties from `SPRING_APPLICATION_JSON` (inline JSON embedded in an environment variable or system property).
> 11. Command line arguments.
> 12. `properties` attribute on your tests. Available on [`@SpringBootTest`](https://docs.spring.io/spring-boot/docs/2.7.1/api/org/springframework/boot/test/context/SpringBootTest.html) and the [test annotations for testing a particular slice of your application](https://docs.spring.io/spring-boot/docs/2.7.1/reference/html/features.html#features.testing.spring-boot-applications.autoconfigured-tests).
> 13. [`@TestPropertySource`](https://docs.spring.io/spring-framework/docs/5.3.21/javadoc-api/org/springframework/test/context/TestPropertySource.html) annotations on your tests.
> 14. [Devtools global settings properties](https://docs.spring.io/spring-boot/docs/2.7.1/reference/html/using.html#using.devtools.globalsettings) in the `$HOME/.config/spring-boot` directory when devtools is active.
>
> 上面14种方法配置属性，越往下优先级越高。即：14>13>...>1 （意思就是出现重名属性以后面的配置为准）
>
> Config data files are considered in the following order:
>
> 1. [Application properties](https://docs.spring.io/spring-boot/docs/2.7.1/reference/html/features.html#features.external-config.files) packaged inside your jar (`application.properties` and YAML variants).
> 2. [Profile-specific application properties](https://docs.spring.io/spring-boot/docs/2.7.1/reference/html/features.html#features.external-config.files.profile-specific) packaged inside your jar (`application-{profile}.properties` and YAML variants).
> 3. [Application properties](https://docs.spring.io/spring-boot/docs/2.7.1/reference/html/features.html#features.external-config.files) outside of your packaged jar (`application.properties` and YAML variants).
> 4. [Profile-specific application properties](https://docs.spring.io/spring-boot/docs/2.7.1/reference/html/features.html#features.external-config.files.profile-specific) outside of your packaged jar (`application-{profile}.properties` and YAML variants).

#### 2.2、配置文件（application.yaml/properties/yml）查找位置

- classpath根路径下
- classpath根路径下config目录
- jar包当前目录（发布时）
- jar包当前目录的config目录（发布时）
- /config子目录的**直接一级**子目录（名字随便取，不一定是config，且不适应与classpath类路径下的）

> ***Spring Boot 官方文档：***
>
> 1. From the classpath
>    1. The classpath root
>    2. The classpath `/config` package
> 2. From the current directory
>    1. The current directory
>    2. The `/config` subdirectory in the current directory
>    3. Immediate child directories of the `/config` subdirectory
>
> 上面5种配置文件配置属性，越往下优先级越高。即：5>4>...>1 （意思就是出现重名属性以后面的配置为准）

#### 2.3、配置文件加载顺序

- 当前jar包内部的`application.properties/yaml/yml`
- 当前jar包内部的`application - [envProfile].properties/yaml/yml`
- 引用的jar包外的`application.properties/yaml/yml`
- 引用的jar包外的`application - [envProfile].properties/yaml/yml`

越往下优先级越高，后面的覆盖前面的

> 自己可以将2.2和2.3整合起来详细区分每一个加载顺序：
>
> - jar包内部
>   1. jar包内classpath根路径下
>      - 默认的
>      - profile的
>   2. jar包内classpath根路径/config下
>      - 默认的
>      - profile
> - jar包外部
>   1. jar包所在目录
>      - 默认的
>      - profile的
>   2. jar包所在的/config子目录
>      - 默认的
>      - profile的
>   3. /config的直接一级子目录
>      - 默认的
>      - profile的

#### 2.4、总结

***指定环境Profile优先、jar包外所在目录的优先、后面的可以覆盖前面的同名配置项***

### 3、自定义Starter

#### 3.1、starter启动原理

- 自定义的Starter，引入的只是一个pom文件，并没有任何代码，所有的自动配置项均在其中的一个依赖`xxx-autoconfigure`

- starter-pom中引入所有的依赖，包括xxxx-autoconfigure包

  ![img](assets/image-20220921101047348.png)

- autoconfiguration包中配置使用***META-INF/spring.factories***中EnableAutoConfiguration的值，使得项目启动时加载指定的自动配置类

- 编写自动配置类 **xxxAutoConfiguration** 绑定对应的属性配置类**xxProperties**

  > - **@AutoConfiguration**
  > - **@ConditionalXXX**
  > - **EnableConfigurationProperties** （绑定配置属性类的值，加入到ioc容器中）
  > - **@Bean**
  > - ...

**引入starter** **--- xxxAutoConfiguration --- 容器中放入组件 --- 绑定xxxProperties ---** **yaml配置项**

#### 3.2、自定义starter

一共分为三个项目：

- **ly-hello-spring-boot-starter-autoconfigure** ：自定义场景启动器starter的自动配置类
- **ly-hello-spring-boot-satrter**：自定义的场景起动器
- **boot-09-hello-test**：自己的测试类

> ***项目目的：***创建一个自己的starter启动器，实现sayHello功能。即输入用户名，加上配置文件的前后缀返回返回给用户。
>
> 1. 使用Spring Initializer （不选择任何依赖）创建项目 `ly-hello-spring-boot-starter-autoconfigure`，项目pom文件如下：
>
>    ```xml
>    <!-- ly-hello-spring-boot-starter-autoconfigure-->
>    <?xml version="1.0" encoding="UTF-8"?>
>    <project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
>             xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
>        <modelVersion>4.0.0</modelVersion>
>        <parent>
>            <groupId>org.springframework.boot</groupId>
>            <artifactId>spring-boot-starter-parent</artifactId>
>            <version>2.7.3</version>
>            <relativePath/> <!-- lookup parent from repository -->
>        </parent>
>        <groupId>com.ly</groupId>
>        <artifactId>ly-hello-spring-boot-starter-autoconfigure</artifactId>
>        <version>0.0.1-SNAPSHOT</version>
>        <name>ly-hello-spring-boot-starter-autoconfigure</name>
>        <description>ly-hello-spring-boot-starter-autoconfigure</description>
>        <properties>
>            <java.version>1.8</java.version>
>        </properties>
>        <dependencies>
>            <dependency>
>                <groupId>org.springframework.boot</groupId>
>                <artifactId>spring-boot-starter</artifactId>
>            </dependency>
>            <!-- 由于不进行测试其他的依赖都删掉了，只留下最核心的spring-boot-starter-->
>        </dependencies>
>       
>    </project>
>    ```
>
>    2. 创建`HelloProperties.class`，用于绑定yaml配置文件的配置属性类
>
>    ```java
>   @ConfigurationProperties(prefix = "ly.hello") //绑定配置文件的前缀
>    public class HelloProperties {
>    
>        private String prefix;
>           private String suffix;
>    	//getter和setter方法
>        ...
>    }
>    ```
> 
> 3. 创建核心服务类`HelloService.class`实现sayHello方法
>
>       ~~~java
>   public class HelloService {
>        @Autowired //自动注入？ 但是我们没有向ioc添加这个组件啊？ 别急，继续往下看
>       private HelloProperties helloProperties;
>    	public String sayHello(String userName) {
>           return helloProperties.getPrefix() + ": " + userName + ">" + helloProperties.getSuffix();
>       }
>    }
>       ~~~
>    
> 4. 核心功能写完了，下面就是实现starter的自动配置功能，创建`HelloServiceAutoConfiguration`用于自动配置
> 
>    ~~~java
>       @AutoConfiguration //表明是个配置类
>    //@ConditionalOnMissingBean(HelloService.class) //生效条件
>    
>   //两个功能：1、自动绑定属性 2、放在ioc容器中（这里就解释了上一步的HelloProperties自动注入问题），但是放在这里还是会有问题，因为如果用户选择自己创建HelloService，那么该配置类就不会生效也就不会向ioc容器中加入 HelloProperties组件，那么创建HelloService就会报错（除非自己再手动加入HelloProperties到ioc容器中太麻烦了），解决方法：@ConditionalOnMissingBean(HelloService.class)放在@Bean上 完美解决
>       @EnableConfigurationProperties(HelloProperties.class)
>   public class HelloServiceAutoConfiguration {
>        @Bean
>       @ConditionalOnMissingBean(HelloService.class) //解决方法，保证配置属性类HelloProperties总是生效
>        public HelloService helloService() {
>           return new HelloService();
>        }
>       }
>    ~~~
> 
> 5. 自动配置写完了，那么就需要默认当引用此starter时自动生效，所以需要在类下 创建`/META-INF/spring.factories`，因为程序启动时会自动启动每个包的`/META-INF/spring.factories`中配置类
>    
>       ~~~properties
>    org.springframework.boot.autoconfigure.EnableAutoConfiguration=\
>    com.ly.hello.auto.HelloServiceAutoConfiguration
>    ~~~
> 
> 6. 使用Maven进行打包，并安装到本地仓库中。`ly-hello-spring-boot-starter-autoconfigure`项目目录结构结构如下：
> 
>    ![img](assets/image-20220921145639788.png)
>
>    7. 使用Maven创建场景启动器starter`ly-hello-spring-boot-satrter`（starter就是一个pom文件，所以用Maven创建工程即可）,并导入上一个工程（自动配置项目）的依赖。pom文件如下
>
>    ~~~xml
>   <!-- ly-hello-spring-boot-starter-->
>    <?xml version="1.0" encoding="UTF-8"?>
>    <project xmlns="http://maven.apache.org/POM/4.0.0"
>            xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
>            xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
>      <modelVersion>4.0.0</modelVersion>
>          <groupId>com.ly</groupId>
>      <artifactId>ly-hello-spring-boot-satrter</artifactId>
>       <version>1.0-SNAPSHOT</version>
>   
>       <properties>
>          <maven.compiler.source>8</maven.compiler.source>
>           <maven.compiler.target>8</maven.compiler.target>
>      </properties>
>    
>       <dependencies>
>           <dependency>
>               <groupId>com.ly</groupId>
>               <!-- ly-hello-spring-boot-starter-autoconfigure 自动配置工程-->
>               <artifactId>ly-hello-spring-boot-starter-autoconfigure</artifactId>
>               <version>0.0.1-SNAPSHOT</version>
>              </dependency>
>       </dependencies>
>    </project>
>    ~~~
>    
> 8. starter就是一个pom文件，所以结束了，使用Maven 的install将其打包并安装到本地仓库。`ly-hello-spring-boot-starter`项目结构如下：
> 
>    ![img](assets/image-20220921150234901.png)
> 
>    9. 终于到这一步了，使用Spring Initializer创建一个测试项目`boot-09-hello-test`，勾选spring web依赖即可
> 
> 10. 在测试项目`boot-09-hello-test`中引入自己的场景启动器starter，并刷新
> 
>     ~~~xml
>     <dependency>
>         <groupId>com.ly</groupId>
>         <artifactId>ly-hello-spring-boot-satrter</artifactId>
>         <version>1.0-SNAPSHOT</version>
>        </dependency>
>     ```
>     ~~~
>
>        依赖关系如下：![img](assets/image-20220921150658422.png)
>
> 11. 创建一个测试controller，使用自动配置的`HelloService`
>
>     ~~~java
>    @RestController
>     public class HelloServiceTest {
>        @Autowired
>         private HelloService helloService;
>    
>         @GetMapping("/")
>         public String hello() {
>             return helloService.sayHello("ly");
>         }
>     }
>     ~~~
> 
>12. yaml配置文件中，绑定`HelloProperties`属性配置类的前后缀 `ly.hello`
>     
>    ~~~properties
>     ly.hello.prefix=hello
>    ly.hello.suffix=666
>     ~~~
>
> 12. 启动服务测试![img](assets/image-20220921151006302.png)
>

### 4、Spring Boot原理

Spring原理【Spring注解】、SpringMVC原理、自动配置原理、SpringBoot原理

#### 4.1、SpringBoot的启动过程

分析：`SpringApplication.run(Boot09HelloTestApplication.class, args);`的运行过程

```java
public static ConfigurableApplicationContext run(Class<?>[] primarySources, String[] args) {
    //先创建，再运行
    return (new SpringApplication(primarySources)).run(args);
}
```

1. ***创建（new）SpringApplication***

> - 给SpringApplication类保存一信息
>
>   如当前web模式是响应式还是原生servlet，资源加载器，主程序类们等
>
> - 创建BootStrapper启动类，来源为：所有包类路径下`/META-INF/spring.factories`中的`org.springframework.boot.Bootstrapper`的 属性 （现版本已经删掉）
>
> - 设置初始化器**ApplicationContextInitializer**，`getSpringFactoriesInstances()`方法去所有包的类路径下`/META-INF/spring.factories`中查找==`org.springframework.context.ApplicationContextInitializer`==的属性
>
>   > 找到了七个，5个在spring-boot包，2个在spring的autoconfiguration包下
>   >
>   > ```properties
>   > # spring-boot-autoconfiguration
>   > org.springframework.context.ApplicationContextInitializer=\
>   > org.springframework.boot.autoconfigure.SharedMetadataReaderFactoryContextInitializer,\
>   > org.springframework.boot.autoconfigure.logging.ConditionEvaluationReportLoggingListener
>   > 
>   > # spring-boot
>   > org.springframework.context.ApplicationContextInitializer=\
>   > org.springframework.boot.context.ConfigurationWarningsApplicationContextInitializer,\
>   > org.springframework.boot.context.ContextIdApplicationContextInitializer,\
>   > org.springframework.boot.context.config.DelegatingApplicationContextInitializer,\
>   > org.springframework.boot.rsocket.context.RSocketPortInfoApplicationContextInitializer,\
>   > org.springframework.boot.web.context.ServerPortInfoApplicationContextInitializer
>   > ```
>   >
>   > 
>
> - 设置监听器**ApplicationListener**，`getSpringFactoriesInstances()`方法去所有包的类路径下`/META-INF/spring.factories`中查找==`org.springframework.context.ApplicationListener`==的属性
>
>   > 找到了11个，10个在spring-boot包，1个在spring的autoconfiguration包下
>
> - 设置当前项目主程序所在的类
>
>   > 原理：程序运行到当前代码处，内存中 所有堆栈类从上向下遍历，如果哪个类有main方法那么这个类就是主程序所在的类
>   >
>   > ![img](assets/image-20220921155806657.png)

2.***运行（run）SpringApplication***

- 创建并启动StopWatch 启停监听器，并在内部记录下启动的时间（单位：纳秒）

- 创建引导上下文Context环境 **CreateBootstrapContext **，并获取到所有之前的 **bootstrappers(Spring.factories配置的) 挨个执行** intitialize() 来完成对引导启动器上下文环境设置（现版本已经删掉）

- 让当前应用进入**headless**模式，即：java.awt.headless （true）

- 获取当前应用的所有运行监听器==**SpringApplicationRunListener**，**还是从spring.factories中找SpringApplicationRunListener类型的**==（正常为1个：EventPublishingRunListener时间发布监听器，用于监听事件发布的）

  > ```java
  > return new SpringApplicationRunListeners(logger,
  >     //getSpringFactoriesInstances 看到他别犹豫，spring.factories
  >       getSpringFactoriesInstances(SpringApplicationRunListener.class, types, this, args));
  > ```
  >
  
- 遍历上一步的所有的运行监听器==**SpringApplicationRunListener**，挨个调用`starting`方法==启动监听器。

- 封装main参数即命令行启动参数到**ApplicationArguments**

- 准备应用需要的环境 `prepareEnvironment`

  > - 获取或创建基础环境信息：**StandardServletEnvironment（原生Servlet应用）**
  >
  > - 配置基础环境信息，
  >
  >   配置的就是前面的ApplicationArguments
  >
  >   1. 环境变量添加类型转换服务（如：string转int等，为了将配置文件的进行转换）
  >   2. 读取配置文件属性（包括servlet的iniitparam），添加到环境变量
  >   3. 激活Spring boot的profile对应的环境（`application-[env].yaml`）
  >
  > - 遍历调用运行监听器==**SpringApplicationRunListener**的**environmentPrepared**方法==，通知所有的监听器当前应用运行所需要的环境environment已经准备就绪（用于创建ioc容器）。
  >
  > - 把当前环境environment绑定到springApplication中
  >
  > - 如果不是用户自定义的环境，将当前获取的环境进行类型转换（convertEnvironmentIfNecessary）
  >
  > - 将`ConfigurationPropertySources`附加到environment，用于解析文件

- 配置一些需要忽略的bean信息，就是设置系统参数 `System.setProperty(spring.beaninfo.ignore,true)`

- 打印spring的banner图标

  ![img](assets/image-20220922135956215.png)

- ***创建ioc容器即：ApplicationContext（Spring的熟悉流程）***

  > 根据当前应用类型**webApplicationType**创建一个空的，webioc容器
  >
  > | **原生Servlet类型** | webioc容器     | **AnnotationConfigServletWebServerApplicationContext**  |
  > | ------------------- | -------------- | ------------------------------------------------------- |
  > | **响应式Reactive**  | **webioc容器** | **AnnotationConfigReactiveWebServerApplicationContext** |
  > | **都不是**          | **ioc容器**    | **AnnotationConfigApplicationContext**                  |

- 记录**SpringBootExceptionReporter**类，还是从**spring.factories**中读取

- 配置**ApplicationContext**的属性信息（就是ioc容器） `prepareContext`

  > 1. 将上面创建好的环境信息保存到ioc容器中
  >
  > 2. `postProcessApplicationContext(context)`
  >
  > 3. **`applyInitializers(context)`**
  >
  >    - 获取**第一大步中创建**的**ApplicationContextInitializer（spring.factories的）**
  >
  >    - 遍历所有ApplicationContextInitializer，**调用`initialize()`初始化方法，对ioc容器进行初始化扩展**
  >
  >      > 如：设置一些额外属性啊，ioc容器加一些后置处理器，BeanFactory，BeanFactory后置处理器等等
  >
  > 4. **`listeners.contextPrepared(context);`**
  >
  >    - 获取**第一大步中创建**的**SpringApplicationRunListener（spring.factories的）**
  >
  >    - 遍历所有的==SpringApplicationRunListener，**调用contextPrepared()方法**==
  >
  >      > 因为此处就只有一个**EventPublishingRunListener**监听器，所以此处只有一个作用：**使用多播器，发布ApplicationContextInitializedEvent事件 ，表示ioc容器准备完成**
  >
  > 5. 默认启动logStartupInfo，则控制台/日志打印日志
  >
  >    - 打印程序启动信息（进程id，hostname，程序位置等等）
  >    - 打印profile环境信息，如果没指定默认为default
  >
  > 6. 使用ioc的Beanfactory，**将命令行启动参数的对象ApplicationArguments加入到ioc容器中**
  >
  > 7. 使用ioc的Beanfactory，**将Banner（打印spring图标那个）加入到ioc容器中**
  >
  > 8. 如果ioc的BeanFactory是**DefaultListableBeanFactory（默认）**类型，**则默认不允许修改bean的定义信息**`setAllowBeanDefinitionOverriding(this.allowBeanDefinitionOverriding)`
  >
  > 9. **如果是懒加载，给ioc容器添加懒加载的后置处理器 LazyInitializationBeanFactoryPostProcessor**
  >
  > 10. **将主程序(包含main方法的)加载到ioc容器中**
  >
  >     > 包括一些其他属性，主程序所在的目录等。方便下面进行包扫描（主程序所在的包）
  >
  > 11. ==**listeners.contextLoaded(context)**==
  >
  >     - 遍历上面所有的**SpringApplicationRunListener**，将所有的Linstener加入到ioc容器中（如果有监听器实现了`ApplicationContextAware`接口，就把ioc容器加入到该listener中）
  >
  >       > 实现了`ApplicationContextAware`接口就能拿到ioc容器，，严谨！👍
  >
  >     - 使用**事件多播器Multicaster**，将**应用准备完成事件ApplicationPreparedEvent发布出去，方便listener捕获处理（此阶段还没创建bean但是bean定义信息已被加载）**

- ***刷新ioc容器 `refreshContext(context)`即：ApplicationContext（Spring核心源码）***

  > 此阶段还没创建bean但是bean定义信息已被加载，**作用：创建容器所有组件**

- `afterRefresh(context, applicationArguments)`容器刷新完成后的工作

  > 默认是空方法，留给开发者作扩展用的

- `stopWatch.stop()` 记录下停止的时间（单位：纳秒）【看看run过程耗费了多少时间】

- 控制台打印Application启动成功，和花费的秒数

- ==**listeners.started(context);**==再次调用所有的监听器（默认只有：**EventPublishingRunListener**，还是根据spring.factories中来的）

  > 再次使用多播器multicaster，**发布应用Application启动成功事件ApplicationStartedEvent**，让一下listener捕获处理

- `callRunners(context, applicationArguments)`调用所有的Runners

  > 获取ioc容器中==**所有ApplicationRunner**类型和**CommandLineRunner**类型的组件==，按照Ordered接口排序，然后遍历调用Runer方法。
  >
  > **目的：**用于应用启动做一次性的事情

- **【不一定执行】如果发生异常，调用`handleRunFailure()` 里面还调用SpringApplicationRunListeners**

  > - 再次使用多播器multicaster，**发布ExitCodeEvent事件**
  > - 执行==**listeners.failed(context, exception)**方法==，遍历调用所以listener的**callFailedListener()**方法====

- ==**listeners.running(context)**==

  > - 再次使用多播器multicaster，**发布ApplicationReadyEvent事件**

- **【不一定执行，和上上一步完全一样】如果发生异常，调用`handleRunFailure()` 里面还调用SpringApplicationRunListeners**

- 返回ioc容器

注意上面的创建(new)和运行(run)的linstener，包含两种： SpringApplicationRunListener 是spring.factories中的 ApplicationListener 是spring中的

***核心接口：***

```java
public interface SpringApplicationRunListener {

   default void starting() {}
   default void environmentPrepared(ConfigurableEnvironment environment) {}
   default void contextPrepared(ConfigurableApplicationContext context) {}
   default void contextLoaded(ConfigurableApplicationContext context) {}
   default void started(ConfigurableApplicationContext context) {}
   default void running(ConfigurableApplicationContext context) {}
   default void failed(ConfigurableApplicationContext context, Throwable exception) {}
}
```

#### 4.2、Application Events and Listeners

详细了解Spring Boot启动每个过程**listener发布事件的时机**

官方文档：[features.html#boot-features-application-events-and-listeners](https://docs.spring.io/spring-boot/docs/current/reference/html/spring-boot-features.html#boot-features-application-events-and-listeners)

> ==实现自定义的：==
>
> > **ApplicationContextInitializer**
> >
> > **ApplicationListener**
> >
> > **SpringApplicationRunListener**
> >
> > **ApplicationRunner** ：用于应用启动做一次性的事情
> >
> > **CommandLineRunner **：用于应用启动做一次性的事情
>
> ==用于监听springboot启动过程的每一步骤==

***创建自己的 ApplicationContextInitializer***

```java
public class MyApplicationContextInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {
    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        System.out.println("MyApplicationContextInitializer   ...initialize...");
    }
}
```

***创建自己的 ApplicationListener***

```java
public class MyApplicationListener implements ApplicationListener<ApplicationEvent> {
    @Override
    public void onApplicationEvent(ApplicationEvent event) {
        System.out.println("MyApplicationListener ...onApplicationEvent..");
        System.out.println(event.getClass());
    }
}
```

***创建自己的 SpringApplicationRunListener***

```java
public class MySpringApplicationRunListener implements SpringApplicationRunListener {
    
    private SpringApplication springApplication;     
    //需要一个有参构造器，且必须是这两个参数
    public MySpringApplicationRunListener(SpringApplication application, String[] args) {
        this.springApplication=application;
        System.out.println("MySpringApplicationRunListener  ...instance...");
    }

    @Override
    public void starting() {
        System.out.println("MySpringApplicationRunListener  ... starting ..." );
    }

    @Override
    public void environmentPrepared(ConfigurableEnvironment environment) {
        System.out.println("MySpringApplicationRunListener  ... environmentPrepared ..." );
    }

    @Override
    public void contextPrepared(ConfigurableApplicationContext context) {
        System.out.println("MySpringApplicationRunListener  ... contextPrepared ..." );
    }

    @Override
    public void contextLoaded(ConfigurableApplicationContext context) {
        System.out.println("MySpringApplicationRunListener  ... contextLoaded ..." );
    }

    @Override
    public void started(ConfigurableApplicationContext context) {
        System.out.println("MySpringApplicationRunListener  ... started ..." );
    }

    @Override
    public void running(ConfigurableApplicationContext context) {
        System.out.println("MySpringApplicationRunListener  ... running ..." );
    }

    @Override
    public void failed(ConfigurableApplicationContext context, Throwable exception) {
        System.out.println("MySpringApplicationRunListener  ... failed ..." );
    }
}
```

***创建自己的 ApplicationRunner***

```java
@Component
public class MyApplicationRunner implements ApplicationRunner {
    @Override
    public void run(ApplicationArguments args) throws Exception {
        System.out.println("MyApplicationRunner ... run ...");
    }
}
```

***创建自己的 CommandLineRunner***

```java
@Component
public class MyCommandLineRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        System.out.println("MyCommandLineRunner    ...run..");
    }
}
```

***监听器和初始化器放入：类路径下/META-INF/spring.factories***

```properties
# Run Listeners
org.springframework.boot.SpringApplicationRunListener=\
com/lsx/boot/listener/MySpringApplicationRunListener

# Application Listeners
org.springframework.context.ApplicationListener=\
com.lsx.boot.listener.MyApplicationListener

# Application Context Initializers
org.springframework.context.ApplicationContextInitializer=\
com.lsx.boot.listener.MyApplicationContextInitializer
```

***启动测试：***

> ```
> MySpringApplicationRunListener  ...instance...
> MyApplicationListener ...onApplicationEvent..
> class org.springframework.boot.context.event.ApplicationStartingEvent
> MySpringApplicationRunListener  ... starting ...
> MyApplicationListener ...onApplicationEvent..
> class org.springframework.boot.context.event.ApplicationEnvironmentPreparedEvent
> MySpringApplicationRunListener  ... environmentPrepared ...
> 
>   .   ____          _            __ _ _
>  /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
> ( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
>  \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
>   '  |____| .__|_| |_|_| |_\__, | / / / /
>  =========|_|==============|___/=/_/_/_/
>  :: Spring Boot ::        (v2.3.7.RELEASE)
> 
> MyApplicationContextInitializer   ...initialize...
> MyApplicationListener ...onApplicationEvent..
> class org.springframework.boot.context.event.ApplicationContextInitializedEvent
> MySpringApplicationRunListener  ... contextPrepared ...
> 2022-09-22 16:42:17.241  INFO 12224 --- [           main] com.ly.boot.Boot09HelloTestApplication   : Starting Boot09HelloTestApplication on DESKTOP-O5VMOIK with PID 12224 (D:\JavaWork\SpringBoot\boot-09-hello-test\target\classes started by admin in D:\JavaWork\SpringBoot\boot-09-hello-test)
> 2022-09-22 16:42:17.245  INFO 12224 --- [           main] com.ly.boot.Boot09HelloTestApplication   : No active profile set, falling back to default profiles: default
> MyApplicationListener ...onApplicationEvent..
> class org.springframework.boot.context.event.ApplicationPreparedEvent
> MySpringApplicationRunListener  ... contextLoaded ...
> 2022-09-22 16:42:18.969  INFO 12224 --- [           main] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat initialized with port(s): 8080 (http)
> 2022-09-22 16:42:18.980  INFO 12224 --- [           main] o.apache.catalina.core.StandardService   : Starting service [Tomcat]
> 2022-09-22 16:42:18.981  INFO 12224 --- [           main] org.apache.catalina.core.StandardEngine  : Starting Servlet engine: [Apache Tomcat/9.0.41]
> 2022-09-22 16:42:19.068  INFO 12224 --- [           main] o.a.c.c.C.[Tomcat].[localhost].[/]       : Initializing Spring embedded WebApplicationContext
> 2022-09-22 16:42:19.069  INFO 12224 --- [           main] w.s.c.ServletWebServerApplicationContext : Root WebApplicationContext: initialization completed in 1748 ms
> 2022-09-22 16:42:19.285  INFO 12224 --- [           main] o.s.s.concurrent.ThreadPoolTaskExecutor  : Initializing ExecutorService 'applicationTaskExecutor'
> 2022-09-22 16:42:19.470  INFO 12224 --- [           main] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat started on port(s): 8080 (http) with context path ''
> MyApplicationListener ...onApplicationEvent..
> class org.springframework.boot.web.servlet.context.ServletWebServerInitializedEvent
> MyApplicationListener ...onApplicationEvent..
> class org.springframework.context.event.ContextRefreshedEvent
> 2022-09-22 16:42:19.485  INFO 12224 --- [           main] com.ly.boot.Boot09HelloTestApplication   : Started Boot09HelloTestApplication in 2.945 seconds (JVM running for 4.485)
> MyApplicationListener ...onApplicationEvent..
> class org.springframework.boot.context.event.ApplicationStartedEvent
> MyApplicationListener ...onApplicationEvent..
> class org.springframework.boot.availability.AvailabilityChangeEvent
> MySpringApplicationRunListener  ... started ...
> MyApplicationRunner ... run ...
> MyCommandLineRunner    ...run..
> MyApplicationListener ...onApplicationEvent..
> class org.springframework.boot.context.event.ApplicationReadyEvent
> MyApplicationListener ...onApplicationEvent..
> class org.springframework.boot.availability.AvailabilityChangeEvent
> MySpringApplicationRunListener  ... running ...
> MyApplicationListener ...onApplicationEvent..
> class org.springframework.boot.availability.AvailabilityChangeEvent
> MyApplicationListener ...onApplicationEvent..
> class org.springframework.context.event.ContextClosedEvent
> 2022-09-22 16:45:42.159  INFO 12224 --- [extShutdownHook] o.s.s.concurrent.ThreadPoolTaskExecutor  : Shutting down ExecutorService 'applicationTaskExecutor'
> 
> Process finished with exit code 130
> ```