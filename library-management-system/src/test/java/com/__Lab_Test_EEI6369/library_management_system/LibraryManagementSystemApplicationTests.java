
package com.__Lab_Test_EEI6369.library_management_system;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ConfigurableApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;

@SpringBootTest
class LibraryManagementSystemApplicationTests {

    // Test 1: Check whether application context loads
    @Test
    void contextLoads() {
    }

    // Test 2: Test main method
    @Test
    void testMain() {

        try (var mockedSpringApplication =
                     mockStatic(SpringApplication.class)) {

            ConfigurableApplicationContext context =
                    mock(ConfigurableApplicationContext.class);

            mockedSpringApplication.when(() ->
                    SpringApplication.run(
                            LibraryManagementSystemApplication.class,
                            new String[0]
                    )
            ).thenReturn(context);

            LibraryManagementSystemApplication.main(new String[0]);

            mockedSpringApplication.verify(() ->
                    SpringApplication.run(
                            LibraryManagementSystemApplication.class,
                            new String[0]
                    )
            );

            assertNotNull(context);
        }
    }
}

