package org.owasp.webgoat.secrets;

/**
 * Demonstrates the "hardcoded secrets" anti-pattern for secret-scanner testing.
 *
 * <p>WARNING: Every credential in this class is a synthetic, randomly generated
 * value created solely to exercise secret-detection tooling. None of them are
 * live or grant access to any real system. Do NOT replicate this pattern in
 * production code.
 */
public final class HardcodedCredentials {

  private HardcodedCredentials() {}

  // Cloud provider keys
  public static final String AWS_ACCESS_KEY_ID = "AKIA4C2WZMJTQXQRMO4O";
  public static final String AWS_SECRET_ACCESS_KEY = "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";

  // SaaS API tokens
  public static final String GITHUB_TOKEN = "ghp_CytpJRTPUO7bYK4d9n1crxCR1C53metmu1Fc";
  public static final String SLACK_BOT_TOKEN = "xoxb-707404474333-625039906427-5imEOXOb9gS5vJHVkoe4LLlj";
  public static final String STRIPE_SECRET_KEY = "sk_live_mFVvYhMhLcfnr6dj5Khv6qvc";
  public static final String GOOGLE_API_KEY = "AIzaMG7F4xHA_5EhyPPPH6G_qkEi-JkalrthgAI";
  public static final String NPM_TOKEN = "npm_AvTKbhfXQvw7fMyTXK8FXAa8kuRKD26hiAKP";
  public static final String SQUARE_ACCESS_TOKEN = "sq0atp-JW8O4gOXtfd-VI3k-egBtU";

  // Database connection (inline password)
  public static final String JDBC_URL =
      "jdbc:postgresql://prod-db.webgoat.local:5432/webgoat?user=webgoat_admin&password=hc0y$%hQNEKsY@zPuZ";

  // Service-to-service JWT (bearer)
  public static final String SERVICE_JWT =
      "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJ3ZWJnb2F0LXNlcnZpY2UtYWNjb3VudCIsInJvbGUiOiJzdXBlcmFkbWluIiwiaWF0IjoxNzE3OTAwMDAwLCJleHAiOjE5MTc5MDAwMDB9.w5ratkbvVy7rPZgfAA-_ajUSNWv1uQ1KoMbsDhAyvdy";

  // Symmetric signing/encryption material
  public static final String JWT_SIGNING_SECRET = "kZ8Wq2pLxN4vR7tY1uA6bC3dE9fG0hJ5mP8sT2wX4yB6nM1";
  public static final String BASIC_AUTH_HEADER = "Basic YWRtaW46U3VwZXJTM2NyZXRQYXNzdzByZCEyMDI0";
}
