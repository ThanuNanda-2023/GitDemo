Feature: Search & place the order for Products

@smoke
Scenario: Search Experience for product search in both home & offers page

Given User is on GreenCart Landing part
When User searched with shortname "Tom" and extracted actual name of product
Then User searched for same shortname "Tom" in offers page to check if product exists