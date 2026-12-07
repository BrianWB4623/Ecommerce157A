package cs157a.ecommerce157a;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.boot.webmvc.test.autoconfigure.*;
import org.springframework.boot.test.context.*;
import org.springframework.test.web.servlet.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ApplicationIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void homepageLoads() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk());
    }

    @Test
    void shopPageLoads() throws Exception {
        mockMvc.perform(get("/shop"))
                .andExpect(status().isOk());
    }

    @Test
    void productDetailsPageLoads() throws Exception {
        mockMvc.perform(get("/product-details")
                        .param("id", "1"))
                .andExpect(status().isOk());
    }
}
