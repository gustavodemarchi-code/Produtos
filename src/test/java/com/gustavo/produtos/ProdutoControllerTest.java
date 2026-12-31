package com.gustavo.produtos;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

@SpringBootTest
@AutoConfigureMockMvc
class ProdutoControllerTest {

    private static final String JSON = """
            {"codigo": 1, "nome": "Notebook", "preco": 3500.00, "marca": "Dell"}
            """;

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ProdutoRepository repository;

    @BeforeEach
    void limpar() {
        repository.deleteAll();
    }

    private static MockHttpServletRequestBuilder json(MockHttpServletRequestBuilder request, String body) {
        return request.contentType(MediaType.APPLICATION_JSON).content(body);
    }

    @Test
    void cadastraEBusca() throws Exception {
        mvc.perform(json(post("/produtos"), JSON)).andExpect(status().isCreated());
        mvc.perform(get("/produtos/1")).andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Notebook"));
        mvc.perform(get("/produtos")).andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void rejeitaDuplicadoEInvalido() throws Exception {
        mvc.perform(json(post("/produtos"), JSON)).andExpect(status().isCreated());
        mvc.perform(json(post("/produtos"), JSON)).andExpect(status().isBadRequest());
        mvc.perform(json(post("/produtos"), "{\"codigo\": 2}")).andExpect(status().isBadRequest());
    }

    @Test
    void alteraEExclui() throws Exception {
        mvc.perform(json(post("/produtos"), JSON)).andExpect(status().isCreated());
        mvc.perform(json(put("/produtos/1"), JSON.replace("Notebook", "Monitor")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Monitor"));
        mvc.perform(delete("/produto/1")).andExpect(status().isOk());
        mvc.perform(get("/produtos/1")).andExpect(status().isNotFound());
        mvc.perform(delete("/produtos/1")).andExpect(status().isBadRequest());
        mvc.perform(json(put("/produtos/1"), JSON)).andExpect(status().isBadRequest());
    }
}
