package br.pucminas.matriculas;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "spring.config.import=",
        "spring.mongodb.uri=mongodb://localhost:27017/teste",
        "app.jwt.secret=chave-de-teste-com-pelo-menos-32-caracteres",
        "app.seed.senha-inicial="
})
class SistemaMatriculasApplicationTests {

    @Test
    void contextLoads() {
    }
}
