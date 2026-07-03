package com.example.learn;

import com.example.learn.entity.Test;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.SparkSession;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;


@EnableConfigurationProperties(value = {Test.class})
@SpringBootApplication
public class LearnApplication {

    public static void main(String[] args) {
        /**
         * 测试 mapstruct
         */
//        var source = new Source(1, "test", "test");
//        Target target = Converter.INSTANCE.convert(source);
//        System.out.println(JSON.toJSON(target));
        /**
         * spark测试
         */
//        SparkSession spark = SparkSession.builder().appName("LearnApplication").master("local[*]").getOrCreate();
//        Dataset<Row> sql = spark.sql("select * from USERS");
//        sql.show();
//        sql.printSchema();
//        sql.select("USERNAME").show();
//        sql.select(sql.col("USERNAME"), sql.col("PASSWORD").plus("_")).show();
//        sql.filter(sql.col("USERNAME").like("%admin%")).show();
//        sql.groupBy(sql.col("USERNAME")).count().show();
//        Properties properties = new Properties();
//        properties.setProperty("usernmae", "SCSP");
//        properties.setProperty("password", "Dameng@8888");
//        Dataset<Row> users = spark.newSession().read().jdbc("jdbc:dm://10.83.44.23:5236/SCSP", "USERS", properties);
//        users.show();
//        Dataset<Row> userNameSet = users.select(users.col("USERNAME")).filter(users.col("USERNAME").like("%admin%"));
//        userNameSet.map((MapFunction<Row, String>) row -> row.getString(0), Encoders.STRING()).show();
//        userNameSet.flatMap(row -> Arrays.asList(row.getString(0).split("")), Encoders.STRING()).show();

//        var source = new ArrayList<String>();
//        for (int i = 0; i < 10; i++){
//            source.add("test" + i);
//        }
//        /**
//         * flatMap 需要的参数为 stream
//         * map需要的参数为列表
//         */
//        List<String> t = source.stream().flatMap(s -> Arrays.stream(s.split("[1-9]+"))).collect(Collectors.toList());
//        List<Object> collect = source.stream().map(s -> JSON.toJSON(s.split("[1-9]+"))).collect(Collectors.toList());
//        System.out.println(collect);
//        System.out.println(t);
        // netty server
//        ServerBootstrap serverBootstrap = new ServerBootstrap();
//        serverBootstrap.group(new NioEventLoopGroup(1), new NioEventLoopGroup(2));
//        serverBootstrap.channel(NioServerSocketChannel.class);
//        serverBootstrap.childHandler(new ChannelInitializer<SocketChannel>() {
//            @Override
//            protected void initChannel(SocketChannel socketChannel) throws Exception {
//
//            }
//        });
//        serverBootstrap.option(ChannelOption.SO_BACKLOG, 1024);
//        serverBootstrap.childOption(ChannelOption.SO_KEEPALIVE, true);
//        ChannelFuture future = serverBootstrap.bind();
//        try {
//            future.sync();
//            future.channel().closeFuture().sync();
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//        Bootstrap bootstrap = new Bootstrap();
//        bootstrap.group(new NioEventLoopGroup(1));
//        bootstrap.channel(NioServerSocketChannel.class);
//        OperatingSystemMXBean systemMXBean = ManagementFactory.getOperatingSystemMXBean();
//        System.out.println(systemMXBean.getSystemLoadAverage());
//        System.out.println(systemMXBean.getArch());
//        System.out.println(systemMXBean.getAvailableProcessors());
//        System.out.println(systemMXBean.getName());
//        List<MemoryManagerMXBean> memoryManagerMXBeans = ManagementFactory.getMemoryManagerMXBeans();
//        memoryManagerMXBeans.stream().map(bean -> bean.getName()).forEach(System.out::println);
//        MemoryMXBean memoryMXBean = ManagementFactory.getMemoryMXBean();
//        MemoryUsage heapMemoryUsage = memoryMXBean.getHeapMemoryUsage();
//        System.out.println(heapMemoryUsage.getUsed());
//        System.out.println(heapMemoryUsage.getMax());
//        System.out.println(heapMemoryUsage.getCommitted());
//        SpringApplication.run(LearnApplication.class, args);
        SparkSession spark = SparkSession.builder().appName("LearnApplication").master("local[*]").config("spark.some.config.option", "some value").getOrCreate();
        Dataset<String> data = spark.read().textFile("D:\\文档\\业务测试用例（20260326）.xlsx");
        System.out.println(data.count());

    }

}
