package com.leangsim.phoneshope;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")   // ប្រើ profile test (H2)
class PhoneshopeApplicationTests {

	@Test
	void contextLoads() {
	}
}