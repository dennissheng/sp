package org.example.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
@ConfigurationProperties("etcd")
public class EtcdConfig {

    /**
     * etcd注册中心地址
     */
    private List<String> endpoints;

}
