package com.enescokbekler;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
class AppMainTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }


    @Test
    void shouldReturnInfo() throws Exception {
        this.mockMvc.perform(get("/info"))
                .andExpect(status().isOk())
                .andExpect(content().string("devops info:  "));

    }


}
