package bfhl;

import bfhl.dto.BfhlRequest;
import bfhl.dto.BfhlResponse;
import bfhl.service.BfhlServiceImpl;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class BfhlApplicationTests {

	@Test
	void testProcessData() {

		BfhlServiceImpl service = new BfhlServiceImpl();

		BfhlRequest request = new BfhlRequest();

		request.setData(
				Arrays.asList("a","1","334","4","R","$")
		);

		BfhlResponse response =
				service.processData(request);

		assertTrue(response.getIsSuccess());

		assertEquals("339", response.getSum());

		assertEquals("Ra",
				response.getConcatString());
	}
}