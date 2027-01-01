package com.audienceiq.config;
import com.audienceiq.event.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.*;
import java.time.*;
import java.util.*;
import org.slf4j.LoggerFactory;

@Configuration
public class DemoData {
    @Bean
    @ConditionalOnProperty(name="audienceiq.seed.enabled",havingValue="true")
    CommandLineRunner seed(EventRepository repository){
        return args->{
            if(repository.count()!=0) return;
            var random=new Random(618);
            var start=Instant.parse("2026-12-01T00:00:00Z");
            String[] titles={"Morning Brief","City Limits","Weekend Arena","Science Hour","Night Stories","Studio Live"};
            String[] regions={"North","South","East","West"};
            List<ViewEvent> events=new ArrayList<>();
            for(int i=0;i<1800;i++){
                var event=new ViewEvent("demo-"+i,"viewer-"+(1000+random.nextInt(420)),
                    titles[random.nextInt(titles.length)],Platform.values()[random.nextInt(3)],
                    regions[random.nextInt(regions.length)],start.plusSeconds(random.nextLong(14*86400L)),
                    60+random.nextInt(3541));
                events.add(event);
            }
            repository.saveAll(events);
            LoggerFactory.getLogger(DemoData.class).info("Seeded {} synthetic events",events.size());
        };
    }
}
