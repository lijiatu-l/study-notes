package com.example.demo.config;
import com.alibaba.druid.pool.DruidDataSource;
import com.alibaba.druid.support.jakarta.StatViewServlet;
import com.alibaba.druid.support.jakarta.WebStatFilter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import jakarta.servlet.Filter;
import org.springframework.web.bind.annotation.GetMapping;

import javax.sql.DataSource;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@Configuration
public class DruidConfig {

    // @ConfigurationProperties 跟配置文件配置的属性绑定
    @ConfigurationProperties(prefix = "spring.datasource")
    @Bean
    public DataSource druid() {
        return new DruidDataSource();
    }

    // 配置 Druid 的监控
    // 1. 配置一个管理后台的 Servlet
    @Bean
    public ServletRegistrationBean<StatViewServlet> statViewServlet() {
        ServletRegistrationBean<StatViewServlet> bean = new ServletRegistrationBean<>(new StatViewServlet(), "/druid/*");

        /* 初始化参数 */
        Map<String, String> initParams = new HashMap<>();

        // 登录后台的用户名
        initParams.put("loginUsername", "admin");
        // 登录后台的密码
        initParams.put("loginPassword", "123456");
        // 允许谁访问，默认允许所有访问
        initParams.put("allow", "localhost");
        // 拒绝谁访问
        initParams.put("deny", "");

        bean.setInitParameters(initParams);
        return bean;
    }

    // 2. 配置一个 web 监控的 filter
    @Bean
    public FilterRegistrationBean<Filter> webStatFilter() {
        FilterRegistrationBean<Filter> bean = new FilterRegistrationBean<>();
        bean.setFilter(new WebStatFilter());

        /* 初始化参数 */
        Map<String, String> initParams = new HashMap<>();

        // 排除拦截以下请求
        initParams.put("exclusions", "*.js,*.css,/druid/*");

        // 拦截所有请求
        bean.setUrlPatterns(Arrays.asList("/*"));
        bean.setInitParameters(initParams);
        return bean;
    }

}