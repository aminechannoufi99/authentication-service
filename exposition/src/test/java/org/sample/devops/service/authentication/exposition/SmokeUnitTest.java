package org.sample.devops.service.authentication.exposition;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SmokeUnitTest {
    @Autowired
    private AuthenticationController authenticationController;

    @Test
    void loadContext() throws Exception {
        assertThat(authenticationController).isNotNull();
    }
}