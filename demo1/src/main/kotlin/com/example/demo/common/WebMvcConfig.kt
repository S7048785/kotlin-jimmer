package com.example.demo.common

import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer

/**
 * @author Nyxcirea
 * @date 2026/2/14
 * @description: 配置类，用于添加拦截器和资源处理器
 */
@Configuration
class WebMvcConfig : WebMvcConfigurer {

//    override fun addInterceptors(registry: InterceptorRegistry) {
//        registry.addInterceptor(TokenInterceptor()) // 拦截所有路径
//            .addPathPatterns("/**")
//            .excludePathPatterns(
//                "/user/login",
//                "/user/all",
//                "/ts.zip",
//                "/ai/**"
//            )
//            .excludePathPatterns( // Swagger相关路径
//                "/doc.html",
//                "/webjars/**",
//                "/swagger-resources/**",
//                "/v3/**",
//                "/favicon.ico"
//            )
//    }
//
//    override fun addResourceHandlers(registry: ResourceHandlerRegistry) {
//        registry.addResourceHandler("/systemPictures/**")
//            .addResourceLocations("file:" + System.getProperty("user.dir") + File.separator + "uploadFile" + File.separator + "systemPictures" + File.separator);
//        registry.addResourceHandler("/uploadFile/pluginFiles/logo/**")
//            .addResourceLocations("file:" + System.getProperty("user.dir") + File.separator + "uploadFile" + File.separator + "pluginFiles" + File.separator + "logo" + File.separator);
//
//        registry.addResourceHandler("doc.html").addResourceLocations("classpath:/META-INF/resources/");
//        registry.addResourceHandler("/webjars/**").addResourceLocations("classpath:/META-INF/resources/webjars/");
//    }
}