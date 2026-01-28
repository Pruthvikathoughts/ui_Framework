Feature: Practice Page Automation

Scenario: open the browser
  Given User launches the practice page
  Then user should get the pagetitle "Practice Page - Rakesh"

#Radio
Scenario: Validate radio button selection
 Given User launches the practice page
 Then check the title "Radio Button Example"
 When User selects "Radio1"
 And User clicks Validate Form
 Then user should see validation alert message
  And user accepts the alert

#
Scenario: Validate error when no radio selected
Given User launches the practice page
  When User clicks Validate Form
  Then Error message should be displayed

#@Suggestion
 Scenario: Validate suggestion box accepts user input
  Given User launches the practice page
  When User types "Ind" in suggestion box
  Then Entered text should be displayed in suggestion box

#@Dropdown
Scenario: Validate dropdown default state, options, selection, change and reset
  Given User launches the practice page
  Then Dropdown should display "Select" as default value

  When User opens the dropdown
  Then Dropdown should contain options:
    | Select  |
    | Option1 |
    | Option2 |
    | Option3 |

 When User selects "Option1" from dropdown
  Then Alert message should be displayed
  And user accepts the alert
  Then Selected value should be "Option1"

  When User selects "Option2" from dropdown
  Then Alert message should be displayed
  And user accepts the alert
  Then Selected value should be "Option2"

  When User selects "Option3" from dropdown
  Then Alert message should be displayed
  And user accepts the alert
  Then Selected value should be "Option3"

  When User resets dropdown to default
  Then Dropdown should display "Select" as default value


#
#@Checkbox
Scenario: Validate checkbox behavior end-to-end

  Given User launches the practice page

  Then Checkbox "Option1" should be visible
  And Checkbox "Option2" should be visible
  And Checkbox "Option3" should be visible
  And All checkboxes should be unchecked by default

  When User selects checkbox "Option1"
  Then Checkbox "Option1" should be checked
  And Checkbox "Option2" should be unchecked
  And Checkbox "Option3" should be unchecked

  When User selects checkbox "Option2"
  Then Checkbox "Option1" should be checked
  And Checkbox "Option2" should be checked
  And Checkbox "Option3" should be unchecked

  When User unselects checkbox "Option1"
  Then Checkbox "Option1" should be unchecked
  And Checkbox "Option2" should be checked

  When User toggles checkbox "Option2"
  Then Checkbox "Option2" should be unchecked

  When User selects all checkboxes
  Then All checkboxes should be checked

  When User refreshes the page
  Then All checkboxes should be unchecked by default


#
#@Window
#Scenario: Open new window and close it using Close Window button
  #Given User launches the practice page
  #When User clicks on "Open Window"
  #Then A new window should open
  #And User switches to the new window
  #And User closes the new window
  #And User switches back to original window
#
#
#
#
 #Scenario: Open multiple windows and verify count
  #Given User launches the practice page
  #When User clicks on "Open Window" 2 times
  #Then Total window count should be 3
#
#Scenario: Switch between multiple windows
  #Given User launches the practice page
  #When User opens 2 new windows
  #Then User should be able to switch between all windows
  #And User should close all new windows
#
#
#Scenario: Open a new tab and verify page title
  #Given User launches the practice page
  #When User clicks on "Open Tab" button
  #Then A new tab should open
  #And User switches to the new tab
  #And The new tab title should contain "Google"
  #And User closes the new tab
  #And User switches back to the original tab





#@Alert
  Scenario: Validate alert dialog opens and closes on clicking OK
    Given User launches the practice page
    When User clicks on the Alert button
    Then Alert dialog should be displayed
    And User clicks OK on the alert
    Then Alert dialog should be closed

Scenario: Validate confirm alert when user clicks OK
  Given User launches the practice page
  When User clicks on the Confirm button
  Then Confirm alert should be displayed
  And User accepts the confirm alert
  Then Result alert should be displayed with message "You clicked: OK"
  And User accepts the result alert
  Then Alert dialog should be closed


  Scenario: Validate confirm alert when user clicks Cancel
    Given User launches the practice page

    When User clicks on the Confirm button
    Then Confirm alert should be displayed
    And User dismisses the confirm alert
    Then Result alert should be displayed with message "You clicked: Cancel"
    And User accepts the result alert
    Then Alert dialog should be closed


Scenario: Validate prompt alert when user enters name and clicks OK
  Given User launches the practice page
  When User clicks on the Prompt button
  Then Prompt alert should be displayed
  And User enters name "Prithvika" in the prompt
  And User accepts the prompt alert
  Then Result alert should display greeting with name "Prithvika"
  And User accepts the result alert
  Then Alert dialog should be closed


Scenario: Validate prompt alert when user clicks OK without entering name
  Given User launches the practice page
  When User clicks on the Prompt button
  Then Prompt alert should be displayed
  And User accepts the prompt alert without entering name
  Then Result alert should display greeting message
  And User accepts the result alert
  Then Alert dialog should be closed


Scenario: Validate prompt alert when user enters name and clicks Cancel
  Given User launches the practice page
  When User clicks on the Prompt button
  Then Prompt alert should be displayed
  And User enters name "Prithvika" in the prompt
  And User dismisses the prompt alert
  Then Alert dialog should be closed


Scenario: Validate prompt alert when user clicks Cancel without entering name
  Given User launches the practice page
  When User clicks on the Prompt button
  Then Prompt alert should be displayed
  And User dismisses the prompt alert without entering name
  Then Alert dialog should be closed





#
#@Table
#Scenario: Validate web table content
  #Then Web table should contain instructor "Rakesh"
#
#@HideShow
#Scenario: Validate hide and show element
  #When User clicks Hide
  #Then Textbox should not be visible
  #When User clicks Show
  #Then Textbox should be visible
#
#@MouseHover
#Scenario: Validate mouse hover
  #When User hovers on Mouse Hover button
  #Then Hover menu should appear
#
#@Iframe
#Scenario: Validate iframe interaction
  #When User switches to iframe
  #And User clicks "Selenium Webdriver with Java"
  #Then Course page opens
  #When User switches back to main page
  #Then Main page displayed
