package com.alten.api.tienda.moviles.infrastructure.adapter.in.security;

import jakarta.servlet.FilterChain;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

class ApiKeyFilterTest {

    private static final String EXPECTED_API_KEY = "expected-api-key";

    private final ApiKeyFilter apiKeyFilter = new ApiKeyFilter(EXPECTED_API_KEY);
    private final FilterChain filterChain = mock(FilterChain.class);

    @Test
    void shouldContinueRequestWhenApiKeyIsValid() throws Exception {
        MockHttpServletRequest request = request("GET", EXPECTED_API_KEY);
        MockHttpServletResponse response = new MockHttpServletResponse();

        apiKeyFilter.doFilter(request, response, filterChain);

        verify(filterChain).doFilter(request, response);
        assertEquals(200, response.getStatus());
    }

    @Test
    void shouldRejectRequestWhenApiKeyIsMissing() throws Exception {
        MockHttpServletRequest request = request("GET", null);
        MockHttpServletResponse response = new MockHttpServletResponse();

        apiKeyFilter.doFilter(request, response, filterChain);

        assertEquals(401, response.getStatus());
        assertTrue(response.getContentAsString().contains("UNAUTHORIZED"));
        verifyNoInteractions(filterChain);
    }

    @Test
    void shouldRejectRequestWhenApiKeyIsInvalid() throws Exception {
        MockHttpServletRequest request = request("GET", "wrong-api-key");
        MockHttpServletResponse response = new MockHttpServletResponse();

        apiKeyFilter.doFilter(request, response, filterChain);

        assertEquals(401, response.getStatus());
        assertTrue(response.getContentAsString().contains("Missing or invalid API key"));
        verifyNoInteractions(filterChain);
    }

    @Test
    void shouldAllowPreflightOptionsRequestWithoutApiKey() throws Exception {
        MockHttpServletRequest request = request("OPTIONS", null);
        MockHttpServletResponse response = new MockHttpServletResponse();

        apiKeyFilter.doFilter(request, response, filterChain);

        verify(filterChain).doFilter(request, response);
        assertEquals(200, response.getStatus());
    }

    private MockHttpServletRequest request(String method, String apiKey) {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setMethod(method);
        if (apiKey != null) {
            request.addHeader("x-api-key", apiKey);
        }
        return request;
    }
}
