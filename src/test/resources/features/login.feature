Feature: Airtel Login

  @smoke
  Scenario: Login with valid mobile number
    Given user opens Airtel website
    When user logs in using mobile number "9999999999"
    Then OTP screen should be shown