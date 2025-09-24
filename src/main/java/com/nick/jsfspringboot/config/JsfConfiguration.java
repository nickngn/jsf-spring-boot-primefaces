package com.nick.jsfspringboot.config;

import jakarta.el.ELResolver;
import jakarta.faces.annotation.FacesConfig;
import jakarta.faces.application.Application;
import jakarta.faces.event.PostConstructApplicationEvent;
import jakarta.faces.event.SystemEvent;
import jakarta.faces.event.SystemEventListener;
import jakarta.faces.webapp.FacesServlet;
import jakarta.servlet.ServletContext;
import org.springframework.boot.web.servlet.ServletContextInitializer;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.jsf.el.SpringBeanFacesELResolver;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@FacesConfig( // activates JSF 2.3+ features (CDI, EL 3.0, etc.)
        version = FacesConfig.Version.JSF_2_3
)
public class JsfConfiguration implements WebMvcConfigurer {

    @Bean
    public ServletRegistrationBean<FacesServlet> facesServletRegistration() {
        ServletRegistrationBean<FacesServlet> srb =
                new ServletRegistrationBean<>(new FacesServlet(), "*.xhtml");
        srb.setLoadOnStartup(1);
        return srb;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/jakarta.faces.resource/**")
                .addResourceLocations("classpath:/META-INF/resources/");

        registry.addResourceHandler("/resources/**")
                .addResourceLocations("classpath:/META-INF/resources/");
    }

}