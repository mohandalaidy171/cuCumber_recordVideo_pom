Feature: Add To Cart
  As a user
  I want to add products to my cart
  So that I can purchase them later

  @Valid
  Scenario: Successfully add a product to the table
    Given the user is logged in
    When enter product name "productName"
    And enter product price "productPrice"
    And enter product date
    And click on submit form
    Then the product should be added to the cart successfully "productName"
