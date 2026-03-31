Feature: Product Store

  @SmokeTest
  Scenario: HappyPath Verify if user can purchase products in the store
    Given User enters to the product store
    When User adds the following products to the cart
      | category | product          |
      | Laptops  | Sony vaio i7     |
      | Monitors | Apple monitor 24 |
    Then User go to the cart
      And User verifies the listed products
      And User complete the purchase information
        | Name               | Country | City | Credit Card      | Month | Year |
        | Alexander Giovanni | Peru    | Lima | 4012888888881881 | 12    | 2030 |
    When User buys the products
    Then User verifies the successful purchase