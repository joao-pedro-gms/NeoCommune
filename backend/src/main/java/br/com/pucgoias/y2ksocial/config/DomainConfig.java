package br.com.pucgoias.y2ksocial.config;

import br.com.pucgoias.y2ksocial.application.service.PublicarPostService;
import br.com.pucgoias.y2ksocial.domain.port.in.PublicarPostUseCase;
import br.com.pucgoias.y2ksocial.domain.port.out.MessageBrokerPort;
import br.com.pucgoias.y2ksocial.domain.port.out.PostRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainConfig {

    @Bean
    public PublicarPostUseCase publicarPostUseCase(PostRepositoryPort repositoryPort, MessageBrokerPort messageBrokerPort) {
        return new PublicarPostService(repositoryPort, messageBrokerPort);
    }
}
