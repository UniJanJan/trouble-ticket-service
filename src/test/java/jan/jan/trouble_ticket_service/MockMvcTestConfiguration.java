package jan.jan.trouble_ticket_service;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.MockMvcBuilderCustomizer;
import org.springframework.context.annotation.Bean;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

@TestConfiguration(proxyBeanMethods = false)
public class MockMvcTestConfiguration {

    @Bean
    MockMvcBuilderCustomizer mockMvcCustomizer() {
        return builder -> builder.alwaysDo(print());
    }

}

