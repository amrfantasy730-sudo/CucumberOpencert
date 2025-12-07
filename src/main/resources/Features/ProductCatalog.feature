Feature: Product Catalog

  Scenario: User views product catalog and interacts with Sort By,Show options
    Given User navigates to "Monitors" category page
    Then category header should be "Monitors"
    And refine search section should be visible
    And sort options should include "Name (A - Z)"
    And show options should include "10"
    And product "Samsung SyncMaster 941BW" should be visible
    When user clicks on product "Samsung SyncMaster 941BW"
    Then user stays on the same page (product details not opened yet)