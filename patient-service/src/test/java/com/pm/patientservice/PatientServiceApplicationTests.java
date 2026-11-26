package com.pm.patientservice;

import com.pm.patientservice.grpc.BillingServiceGrpcClient;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
class PatientServiceApplicationTests {

	// This tells Spring: "Do not create the real gRPC client. Use a safe mock instead."

	@Test
	void contextLoads() {
	}

}
