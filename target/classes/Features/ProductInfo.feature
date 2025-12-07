Feature: ProductInfo
  Scenario: User opens product details from catalog
    Given user is on the Monitors category page
    When user clicks on product "Samsung SyncMaster 941BW"
    Then product details page for "Samsung SyncMaster 941BW" is displayed
    And product code should be "Product 6"
    And availability should be "In Stock"
    And price should be "$242.00"
    And ex tax price should be "$200.00"