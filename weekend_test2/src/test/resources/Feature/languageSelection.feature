Feature: Select Language on Times of India Website

 Scenario: Select Hindi language from top header
    Given User launches Times of India website
    When User selects Hindi language from language dropdown
    Then Hindi language page should be displayed
