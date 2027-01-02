package com.audienceiq;
import com.audienceiq.event.*;
import java.time.Instant;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ApiIntegrationTest {
    @Autowired MockMvc mvc;
    @Autowired EventRepository repository;
    @BeforeEach void reset(){repository.deleteAll();}

    @Test void summaryForOnePlatform() throws Exception {
        repository.save(new ViewEvent("a","viewer-1","News",Platform.TELEVISION,"North",Instant.parse("2026-12-01T12:00:00Z"),120));
        repository.save(new ViewEvent("b","viewer-1","News",Platform.TELEVISION,"North",Instant.parse("2026-12-01T13:00:00Z"),180));
        mvc.perform(get("/api/v1/analytics/summary").param("from","2026-12-01").param("to","2026-12-01"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.totalEvents").value(2))
            .andExpect(jsonPath("$.uniqueViewers").value(1)).andExpect(jsonPath("$.watchSeconds").value(300));
    }
    @Test void dailyIncludesEmptyDays() throws Exception {
        mvc.perform(get("/api/v1/analytics/daily").param("from","2026-12-01").param("to","2026-12-02"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("$[0].totalEvents").value(0));
    }
    @Test void rejectsInvalidEvent() throws Exception {
        mvc.perform(post("/api/v1/events").contentType("application/json").content("{}"))
            .andExpect(status().isBadRequest());
    }
    @Test void acceptsEvent() throws Exception {
        mvc.perform(post("/api/v1/events").contentType("application/json").content("""
          {"sourceEventId":"sample-1","viewerId":"test-viewer","contentTitle":"News","platform":"MOBILE","region":"North","viewedAt":"2026-12-01T12:30:00Z","watchSeconds":45}
          """)).andExpect(status().isCreated()).andExpect(jsonPath("$.sourceEventId").value("sample-1"));
    }

    @Test
    void summaryDeduplicatesViewersAcrossPlatforms() throws Exception {
        repository.save(new ViewEvent("a", "viewer-1", "News", Platform.TELEVISION, "North", Instant.parse("2026-12-01T12:00:00Z"), 100));
        repository.save(new ViewEvent("b", "viewer-1", "News", Platform.MOBILE, "North", Instant.parse("2026-12-01T13:00:00Z"), 200));
        repository.save(new ViewEvent("c", "viewer-2", "News", Platform.MOBILE, "North", Instant.parse("2026-12-01T14:00:00Z"), 300));

        mvc.perform(get("/api/v1/analytics/summary")
                        .param("from", "2026-12-01")
                        .param("to", "2026-12-01")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalEvents").value(3))
                .andExpect(jsonPath("$.uniqueViewers").value(2))
                .andExpect(jsonPath("$.watchSeconds").value(600));
    }
}
