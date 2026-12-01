package dto.ecom.com.example.demoproj;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.json.JsonMapper;

@Configuration // <-- MUST BE PRESENT
public class JacksonConfig {

    @Bean // <-- MUST BE PRESENT
    public JsonMapper jsonMapper() {
        return JsonMapper.builder()
                .changeDefaultPropertyInclusion(include -> include
                        .withValueInclusion(com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL)
                )
                .build();
    }
}
